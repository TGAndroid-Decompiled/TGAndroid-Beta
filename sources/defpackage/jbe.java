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
public final class jbe implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jbe(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        eke ekeVar;
        t63 t63Var;
        g3f g3fVar;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                fke fkeVar = (fke) this.c;
                boolean z2 = this.b;
                eke ekeVar2 = (eke) this.d;
                try {
                    synchronized (fkeVar.e) {
                        if (fkeVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (fkeVar.e) {
                                ekeVar = (eke) fkeVar.f.poll();
                            }
                            if (ekeVar == null) {
                                ekeVar2.run();
                                return;
                            }
                            ekeVar.run();
                        }
                    }
                } catch (Exception e) {
                    fkeVar.b(e);
                    return;
                }
            case 3:
                tle tleVar = (tle) this.c;
                boolean z3 = this.b;
                jrb jrbVar = tleVar.b;
                if (jrbVar == ((jrb[]) this.d)[0]) {
                    if (z3 && (t63Var = jrbVar.f) != null && (DictationAsr.S((ys3) t63Var.b) || DictationAsr.N((ys3) jrbVar.f.b))) {
                        tleVar.h();
                    }
                    tleVar.a.a();
                    return;
                }
                return;
            case 4:
                bqe bqeVar = (bqe) this.c;
                boolean z4 = this.b;
                au3 au3Var = (au3) this.d;
                xpe xpeVar = bqeVar.r;
                if (xpeVar != null) {
                    xpeVar.detachCurrent();
                    bqeVar.r.d(z4);
                }
                if (au3Var != null) {
                    au3Var.run();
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
                if (tLObject instanceof yhc) {
                    yhc yhcVar = (yhc) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (!z6 && !z6) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(yhcVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = yhcVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.WallPaper wallPaper = yhcVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z6 != z7 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z6 != c || z) && (ord.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (ord.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i3 = wallPaperSettings4.second_background_color;
                                if (i3 != 0 && (i = wallPaperSettings4.third_background_color) != 0) {
                                    g3fVar = new g3f(wallPaperSettings4.background_color, i3, i, wallPaperSettings4.fourth_background_color, null);
                                } else {
                                    g3fVar = new g3f(wallPaperSettings4.background_color, i3, wallPaperSettings4.rotation, null);
                                }
                                g3fVar.a = wallPaper.slug;
                                g3fVar.h = wallPaperSettings4.intensity / 100.0f;
                                g3fVar.f = an.u1(wallPaperSettings4.rotation, false);
                                g3fVar.k = wallPaper;
                                arrayList2.add(g3fVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().u1(1, yhcVar.wallpapers);
                }
                df dfVar = wallpapersListActivity.P;
                if (dfVar != null) {
                    dfVar.dismiss();
                    if (!z5) {
                        wallpapersListActivity.J.E0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jbe(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
