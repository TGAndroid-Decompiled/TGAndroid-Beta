package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.WallpapersListActivity;
public final class txc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public txc(r18 r18Var, Object obj, boolean z, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        oyc oycVar;
        lhd lhdVar;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 1:
                pyc pycVar = (pyc) this.c;
                boolean z2 = this.b;
                oyc oycVar2 = (oyc) this.d;
                try {
                    synchronized (pycVar.e) {
                        if (pycVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (pycVar.e) {
                                oycVar = (oyc) pycVar.f.poll();
                            }
                            if (oycVar == null) {
                                oycVar2.run();
                                return;
                            }
                            oycVar.run();
                        }
                    }
                } catch (Exception e) {
                    pycVar.b(e);
                    return;
                }
            case 2:
                m4d m4dVar = (m4d) this.c;
                boolean z3 = this.b;
                zs3 zs3Var = (zs3) this.d;
                h4d h4dVar = m4dVar.r;
                if (h4dVar != null) {
                    h4dVar.detachCurrent();
                    m4dVar.r.d(z3);
                }
                if (zs3Var != null) {
                    zs3Var.run();
                    return;
                }
                return;
            case 3:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$55((ArrayList) this.d, this.b);
                return;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.b;
                ArrayList arrayList = wallpapersListActivity.b0;
                HashMap hashMap = wallpapersListActivity.c0;
                boolean z5 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.h0;
                ArrayList arrayList2 = wallpapersListActivity.e0;
                if (tLObject instanceof TL_account.TL_wallPapers) {
                    TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z6 = true;
                    if (!z5 && !z5) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(tL_wallPapers.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = tL_wallPapers.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.WallPaper wallPaper = tL_wallPapers.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z5 != z6 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z5 != c || z) && (j6c.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (j6c.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i3 = wallPaperSettings4.second_background_color;
                                if (i3 != 0 && (i = wallPaperSettings4.third_background_color) != 0) {
                                    lhdVar = new lhd(wallPaperSettings4.background_color, i3, i, wallPaperSettings4.fourth_background_color, null);
                                } else {
                                    lhdVar = new lhd(wallPaperSettings4.background_color, i3, wallPaperSettings4.rotation, null);
                                }
                                lhdVar.a = wallPaper.slug;
                                lhdVar.h = wallPaperSettings4.intensity / 100.0f;
                                lhdVar.f = cm.t1(wallPaperSettings4.rotation, false);
                                lhdVar.k = wallPaper;
                                arrayList2.add(lhdVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z6 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().t1(1, tL_wallPapers.wallpapers);
                }
                ee eeVar = wallpapersListActivity.P;
                if (eeVar != null) {
                    eeVar.dismiss();
                    if (!z4) {
                        wallpapersListActivity.J.E0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public txc(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
