package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class n0c extends d6 {
    public final y0c a;

    public n0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        y0c y0cVar = this.a;
        if (i == -1) {
            if (y0cVar.S0(true)) {
                y0cVar.Q0(false);
            }
        } else if (i >= 1 && i <= 3) {
            y0cVar.e1(i, true);
        } else if (i == 4) {
            if (y0cVar.x) {
                eyb.t1(false);
            }
            cyb cybVar = y0cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = y0cVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            cybVar.o = str2;
            cybVar.p = y0cVar.n1;
            cybVar.q = y0cVar.G1;
            if (((int) cybVar.j) == 0) {
                cybVar.j = 4294967296L;
            }
            if (((int) cybVar.k) == 0) {
                cybVar.k = 4294967296L;
            }
            if (((int) cybVar.l) == 0) {
                cybVar.l = 4294967296L;
            }
            if (((int) cybVar.m) == 0) {
                cybVar.m = 4294967296L;
            }
            y0cVar.c1();
            sv7.e().n(y0cVar, sv7.j4);
            eyb.x1(y0cVar.g0, true, false, false, true, false);
            eyb.o();
            sv7.e().k(sv7.y4, y0cVar.g0, Boolean.valueOf(y0cVar.h0), null, -1);
            y0cVar.finishFragment();
        } else if (i == 5) {
            if (y0cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (y0cVar.H1) {
                    sb.append("blur");
                }
                if (y0cVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = y0cVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) y0cVar).currentAccount;
                    sb2.append(mj7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder m = o40.m(b, "?mode=");
                        m.append(sb.toString());
                        b = m.toString();
                    }
                } else if (obj instanceof b7d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = y0cVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    b7d b7dVar = new b7d(str, y0cVar.b1, y0cVar.d1, y0cVar.e1, y0cVar.f1, y0cVar.j1, y0cVar.n1, y0cVar.G1);
                    b7dVar.g = tL_wallPaper2;
                    b = b7dVar.b();
                } else {
                    boolean z = o21.a;
                    return;
                }
                y0cVar.showDialog(new l0c(this, y0cVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (hoa.R <= 3) {
                hoa.R = 10;
                SharedPreferences.Editor edit = mj7.e1().edit();
                int i3 = hoa.R + 1;
                hoa.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = y0cVar.r1.a();
            q0c q0cVar = y0cVar.r1;
            if (q0cVar != null) {
                if (!q0cVar.p()) {
                    y0cVar.m1();
                    return;
                }
                y0cVar.r1.N(true);
                eb9 eb9Var = y0cVar.P1;
                eb9Var.h = true;
                if (a) {
                    eb9Var.L(0);
                } else {
                    eb9Var.L(36);
                }
                y0cVar.P1.start();
                if (y0cVar.O1) {
                    q0c q0cVar2 = y0cVar.r1;
                    float f = 0.0f;
                    if (q0cVar2 != null && q0cVar2.a()) {
                        y0cVar.T1.setVisibility(0);
                        y0cVar.T1.a(y0cVar.p1);
                    } else {
                        y0cVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = y0cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y0cVar.R1.cancel();
                    }
                    float f2 = y0cVar.q1;
                    if (y0cVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    y0cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wjb(this, (byte) 5));
                    y0cVar.R1.addListener(new icb(this, (byte) 11));
                    y0cVar.R1.setDuration(250L);
                    y0cVar.R1.setInterpolator(f73.f);
                    y0cVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = y0cVar.D1;
            if ((obj2 instanceof c7d) && (file = ((c7d) obj2).e) != null) {
                uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                uu6Var.b = false;
                uu6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(uu6Var);
                PhotoViewer.r0().T1(y0cVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new m0c(this, uu6Var), null);
            }
        }
    }
}
