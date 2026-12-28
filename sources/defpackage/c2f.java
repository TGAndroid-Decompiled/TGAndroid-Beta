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
public final class c2f implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public c2f(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        paf pafVar;
        bl2 bl2Var;
        qtf qtfVar;
        int i;
        t1d t1dVar;
        boolean z;
        t1d t1dVar2;
        t1d t1dVar3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                qaf qafVar = (qaf) this.c;
                boolean z2 = this.b;
                paf pafVar2 = (paf) this.d;
                try {
                    synchronized (qafVar.e) {
                        if (qafVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (qafVar.e) {
                                pafVar = (paf) qafVar.f.poll();
                            }
                            if (pafVar == null) {
                                pafVar2.run();
                                return;
                            }
                            pafVar.run();
                        }
                    }
                } catch (Exception e) {
                    qafVar.b(e);
                    return;
                }
            case 3:
                ecf ecfVar = (ecf) this.c;
                boolean z3 = this.b;
                zfb zfbVar = ecfVar.b;
                if (zfbVar == ((zfb[]) this.d)[0]) {
                    if (z3 && (bl2Var = zfbVar.f) != null && (DictationAsr.S((xp3) bl2Var.b) || DictationAsr.N((xp3) zfbVar.f.b))) {
                        ecfVar.h();
                    }
                    ecfVar.a.a();
                    return;
                }
                return;
            case 4:
                qgf qgfVar = (qgf) this.c;
                boolean z4 = this.b;
                zq3 zq3Var = (zq3) this.d;
                mgf mgfVar = qgfVar.r;
                if (mgfVar != null) {
                    mgfVar.detachCurrent();
                    qgfVar.r.d(z4);
                }
                if (zq3Var != null) {
                    zq3Var.run();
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
                if (tLObject instanceof r4d) {
                    r4d r4dVar = (r4d) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (!z6 && !z6) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(r4dVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = r4dVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        s1d s1dVar = r4dVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(s1dVar.slug)) {
                            if ((s1dVar instanceof w1d) && !(s1dVar.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(s1dVar.slug, s1dVar);
                                if (s1dVar.pattern && (document = s1dVar.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(s1dVar);
                                    hashMap2.put(Long.valueOf(s1dVar.document.id), s1dVar);
                                }
                                if (z6 != z7 && ((!(z = s1dVar.pattern) || ((t1dVar3 = s1dVar.settings) != null && t1dVar3.background_color != 0)) && ((z6 != c || z) && (aje.I.o() || (t1dVar2 = s1dVar.settings) == null || t1dVar2.intensity >= 0)))) {
                                    arrayList2.add(s1dVar);
                                }
                            } else if (s1dVar.settings.background_color != 0 && (aje.I.o() || (t1dVar = s1dVar.settings) == null || t1dVar.intensity >= 0)) {
                                t1d t1dVar4 = s1dVar.settings;
                                int i3 = t1dVar4.second_background_color;
                                if (i3 != 0 && (i = t1dVar4.third_background_color) != 0) {
                                    qtfVar = new qtf(t1dVar4.background_color, i3, i, t1dVar4.fourth_background_color, null);
                                } else {
                                    qtfVar = new qtf(t1dVar4.background_color, i3, t1dVar4.rotation, null);
                                }
                                qtfVar.a = s1dVar.slug;
                                qtfVar.h = t1dVar4.intensity / 100.0f;
                                qtfVar.f = nm.u1(t1dVar4.rotation, false);
                                qtfVar.k = s1dVar;
                                arrayList2.add(qtfVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().u1(1, r4dVar.wallpapers);
                }
                ze zeVar = wallpapersListActivity.P;
                if (zeVar != null) {
                    zeVar.dismiss();
                    if (!z5) {
                        wallpapersListActivity.J.E0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public c2f(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
