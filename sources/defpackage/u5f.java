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
public final class u5f implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public u5f(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        lef lefVar;
        cl2 cl2Var;
        mxf mxfVar;
        int i;
        n4d n4dVar;
        boolean z;
        n4d n4dVar2;
        n4d n4dVar3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                mef mefVar = (mef) this.c;
                boolean z2 = this.b;
                lef lefVar2 = (lef) this.d;
                try {
                    synchronized (mefVar.e) {
                        if (mefVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (mefVar.e) {
                                lefVar = (lef) mefVar.f.poll();
                            }
                            if (lefVar == null) {
                                lefVar2.run();
                                return;
                            }
                            lefVar.run();
                        }
                    }
                } catch (Exception e) {
                    mefVar.b(e);
                    return;
                }
            case 3:
                bgf bgfVar = (bgf) this.c;
                boolean z3 = this.b;
                uhb uhbVar = bgfVar.b;
                if (uhbVar == ((uhb[]) this.d)[0]) {
                    if (z3 && (cl2Var = uhbVar.f) != null && (DictationAsr.S((yp3) cl2Var.b) || DictationAsr.N((yp3) uhbVar.f.b))) {
                        bgfVar.l();
                    }
                    bgfVar.a.a();
                    return;
                }
                return;
            case 4:
                okf okfVar = (okf) this.c;
                boolean z4 = this.b;
                ar3 ar3Var = (ar3) this.d;
                jkf jkfVar = okfVar.r;
                if (jkfVar != null) {
                    jkfVar.detachCurrent();
                    okfVar.r.d(z4);
                }
                if (ar3Var != null) {
                    ar3Var.run();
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
                if (tLObject instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (!z6 && !z6) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(l7dVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = l7dVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        m4d m4dVar = l7dVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(m4dVar.slug)) {
                            if ((m4dVar instanceof q4d) && !(m4dVar.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(m4dVar.slug, m4dVar);
                                if (m4dVar.pattern && (document = m4dVar.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(m4dVar);
                                    hashMap2.put(Long.valueOf(m4dVar.document.id), m4dVar);
                                }
                                if (z6 != z7 && ((!(z = m4dVar.pattern) || ((n4dVar3 = m4dVar.settings) != null && n4dVar3.background_color != 0)) && ((z6 != c || z) && (yle.I.o() || (n4dVar2 = m4dVar.settings) == null || n4dVar2.intensity >= 0)))) {
                                    arrayList2.add(m4dVar);
                                }
                            } else if (m4dVar.settings.background_color != 0 && (yle.I.o() || (n4dVar = m4dVar.settings) == null || n4dVar.intensity >= 0)) {
                                n4d n4dVar4 = m4dVar.settings;
                                int i3 = n4dVar4.second_background_color;
                                if (i3 != 0 && (i = n4dVar4.third_background_color) != 0) {
                                    mxfVar = new mxf(n4dVar4.background_color, i3, i, n4dVar4.fourth_background_color, null);
                                } else {
                                    mxfVar = new mxf(n4dVar4.background_color, i3, n4dVar4.rotation, null);
                                }
                                mxfVar.a = m4dVar.slug;
                                mxfVar.h = n4dVar4.intensity / 100.0f;
                                mxfVar.f = nm.u1(n4dVar4.rotation, false);
                                mxfVar.k = m4dVar;
                                arrayList2.add(mxfVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().v1(1, l7dVar.wallpapers);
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

    public u5f(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
