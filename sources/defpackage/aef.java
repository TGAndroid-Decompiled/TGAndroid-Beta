package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class aef implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public aef(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        omf omfVar;
        oh2 oh2Var;
        g5g g5gVar;
        int i;
        jbd jbdVar;
        boolean z;
        jbd jbdVar2;
        jbd jbdVar3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).u0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                pmf pmfVar = (pmf) this.c;
                boolean z2 = this.b;
                omf omfVar2 = (omf) this.d;
                try {
                    synchronized (pmfVar.e) {
                        if (pmfVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (pmfVar.e) {
                                omfVar = (omf) pmfVar.f.poll();
                            }
                            if (omfVar == null) {
                                omfVar2.run();
                                return;
                            }
                            omfVar.run();
                        }
                    }
                } catch (Exception e) {
                    pmfVar.b(e);
                    return;
                }
            case 3:
                dof dofVar = (dof) this.c;
                boolean z3 = this.b;
                qab qabVar = dofVar.b;
                if (qabVar == ((qab[]) this.d)[0]) {
                    if (z3 && (oh2Var = qabVar.f) != null && (DictationAsr.S((io3) oh2Var.b) || DictationAsr.N((io3) qabVar.f.b))) {
                        dofVar.l();
                    }
                    dofVar.a.a();
                    return;
                }
                return;
            case 4:
                ssf ssfVar = (ssf) this.c;
                boolean z4 = this.b;
                kp3 kp3Var = (kp3) this.d;
                nsf nsfVar = ssfVar.r;
                if (nsfVar != null) {
                    nsfVar.detachCurrent();
                    ssfVar.r.d(z4);
                }
                if (kp3Var != null) {
                    kp3Var.run();
                    return;
                }
                return;
            case 5:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$55((ArrayList) this.d, this.b);
                return;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.b;
                ArrayList arrayList = wallpapersListActivity.b0;
                HashMap hashMap = wallpapersListActivity.c0;
                boolean z6 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.h0;
                ArrayList arrayList2 = wallpapersListActivity.e0;
                if (tLObject instanceof nfd) {
                    nfd nfdVar = (nfd) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (!z6 && !z6) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(nfdVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = nfdVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        ibd ibdVar = nfdVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(ibdVar.slug)) {
                            if ((ibdVar instanceof mbd) && !(ibdVar.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(ibdVar.slug, ibdVar);
                                if (ibdVar.pattern && (document = ibdVar.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(ibdVar);
                                    hashMap2.put(Long.valueOf(ibdVar.document.id), ibdVar);
                                }
                                if (z6 != z7 && ((!(z = ibdVar.pattern) || ((jbdVar3 = ibdVar.settings) != null && jbdVar3.background_color != 0)) && ((z6 != c || z) && (ave.I.o() || (jbdVar2 = ibdVar.settings) == null || jbdVar2.intensity >= 0)))) {
                                    arrayList2.add(ibdVar);
                                }
                            } else if (ibdVar.settings.background_color != 0 && (ave.I.o() || (jbdVar = ibdVar.settings) == null || jbdVar.intensity >= 0)) {
                                jbd jbdVar4 = ibdVar.settings;
                                int i3 = jbdVar4.second_background_color;
                                if (i3 != 0 && (i = jbdVar4.third_background_color) != 0) {
                                    g5gVar = new g5g(jbdVar4.background_color, i3, i, jbdVar4.fourth_background_color, null);
                                } else {
                                    g5gVar = new g5g(jbdVar4.background_color, i3, jbdVar4.rotation, null);
                                }
                                g5gVar.a = ibdVar.slug;
                                g5gVar.h = jbdVar4.intensity / 100.0f;
                                g5gVar.f = pm.u1(jbdVar4.rotation, false);
                                g5gVar.k = ibdVar;
                                arrayList2.add(g5gVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().v1(1, nfdVar.wallpapers);
                }
                bf bfVar = wallpapersListActivity.P;
                if (bfVar != null) {
                    bfVar.dismiss();
                    if (!z5) {
                        wallpapersListActivity.J.E0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public aef(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
