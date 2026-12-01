package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class hvb extends d6 {
    public final svb a;

    public hvb(svb svbVar) {
        this.a = svbVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        svb svbVar = this.a;
        if (i == -1) {
            if (svbVar.Q0(true)) {
                svbVar.O0(false);
            }
        } else if (i >= 1 && i <= 3) {
            svbVar.c1(i, true);
        } else if (i == 4) {
            if (svbVar.x) {
                ctb.t1(false);
            }
            atb atbVar = svbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = svbVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            atbVar.o = str2;
            atbVar.p = svbVar.n1;
            atbVar.q = svbVar.G1;
            if (((int) atbVar.j) == 0) {
                atbVar.j = 4294967296L;
            }
            if (((int) atbVar.k) == 0) {
                atbVar.k = 4294967296L;
            }
            if (((int) atbVar.l) == 0) {
                atbVar.l = 4294967296L;
            }
            if (((int) atbVar.m) == 0) {
                atbVar.m = 4294967296L;
            }
            svbVar.a1();
            nr7.e().n(svbVar, nr7.h4);
            ctb.x1(svbVar.g0, true, false, false, true, false);
            ctb.o();
            nr7.e().k(nr7.w4, svbVar.g0, Boolean.valueOf(svbVar.h0), null, -1);
            svbVar.finishFragment();
        } else if (i == 5) {
            if (svbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (svbVar.H1) {
                    sb.append("blur");
                }
                if (svbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = svbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) svbVar).currentAccount;
                    sb2.append(fg7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = m00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof o1d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = svbVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    o1d o1dVar = new o1d(str, svbVar.b1, svbVar.d1, svbVar.e1, svbVar.f1, svbVar.j1, svbVar.n1, svbVar.G1);
                    o1dVar.g = tL_wallPaper2;
                    b = o1dVar.b();
                } else {
                    boolean z = r11.a;
                    return;
                }
                svbVar.showDialog(new fvb(this, svbVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (vja.R <= 3) {
                vja.R = 10;
                SharedPreferences.Editor edit = fg7.e1().edit();
                int i3 = vja.R + 1;
                vja.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = svbVar.r1.b();
            kvb kvbVar = svbVar.r1;
            if (kvbVar != null) {
                if (!kvbVar.A()) {
                    svbVar.k1();
                    return;
                }
                svbVar.r1.K(true);
                r69 r69Var = svbVar.P1;
                r69Var.h = true;
                if (b2) {
                    r69Var.K(0);
                } else {
                    r69Var.K(36);
                }
                svbVar.P1.start();
                if (svbVar.O1) {
                    kvb kvbVar2 = svbVar.r1;
                    float f = 0.0f;
                    if (kvbVar2 != null && kvbVar2.b()) {
                        svbVar.T1.setVisibility(0);
                        svbVar.T1.a(svbVar.p1);
                    } else {
                        svbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = svbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        svbVar.R1.cancel();
                    }
                    float f2 = svbVar.q1;
                    if (svbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    svbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new mia(this, (byte) 27));
                    svbVar.R1.addListener(new qeb(this, (byte) 3));
                    svbVar.R1.setDuration(250L);
                    svbVar.R1.setInterpolator(q53.f);
                    svbVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = svbVar.D1;
            if ((obj2 instanceof p1d) && (file = ((p1d) obj2).e) != null) {
                sr6 sr6Var = new sr6(0, file.getAbsolutePath(), 0, false, 0, 0);
                sr6Var.b = false;
                sr6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(sr6Var);
                PhotoViewer.r0().T1(svbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new gvb(this, sr6Var), null);
            }
        }
    }
}
