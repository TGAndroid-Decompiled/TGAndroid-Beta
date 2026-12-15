package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class p0c extends d6 {
    public final a1c a;

    public p0c(a1c a1cVar) {
        this.a = a1cVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        a1c a1cVar = this.a;
        if (i == -1) {
            if (a1cVar.S0(true)) {
                a1cVar.Q0(false);
            }
        } else if (i >= 1 && i <= 3) {
            a1cVar.e1(i, true);
        } else if (i == 4) {
            if (a1cVar.x) {
                gyb.t1(false);
            }
            eyb eybVar = a1cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = a1cVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            eybVar.o = str2;
            eybVar.p = a1cVar.n1;
            eybVar.q = a1cVar.G1;
            if (((int) eybVar.j) == 0) {
                eybVar.j = 4294967296L;
            }
            if (((int) eybVar.k) == 0) {
                eybVar.k = 4294967296L;
            }
            if (((int) eybVar.l) == 0) {
                eybVar.l = 4294967296L;
            }
            if (((int) eybVar.m) == 0) {
                eybVar.m = 4294967296L;
            }
            a1cVar.c1();
            uv7.e().n(a1cVar, uv7.j4);
            gyb.x1(a1cVar.g0, true, false, false, true, false);
            gyb.o();
            uv7.e().k(uv7.y4, a1cVar.g0, Boolean.valueOf(a1cVar.h0), null, -1);
            a1cVar.finishFragment();
        } else if (i == 5) {
            if (a1cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (a1cVar.H1) {
                    sb.append("blur");
                }
                if (a1cVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = a1cVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) a1cVar).currentAccount;
                    sb2.append(oj7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder m = o40.m(b, "?mode=");
                        m.append(sb.toString());
                        b = m.toString();
                    }
                } else if (obj instanceof d7d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = a1cVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    d7d d7dVar = new d7d(str, a1cVar.b1, a1cVar.d1, a1cVar.e1, a1cVar.f1, a1cVar.j1, a1cVar.n1, a1cVar.G1);
                    d7dVar.g = tL_wallPaper2;
                    b = d7dVar.b();
                } else {
                    boolean z = o21.a;
                    return;
                }
                a1cVar.showDialog(new n0c(this, a1cVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (joa.R <= 3) {
                joa.R = 10;
                SharedPreferences.Editor edit = oj7.e1().edit();
                int i3 = joa.R + 1;
                joa.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = a1cVar.r1.a();
            s0c s0cVar = a1cVar.r1;
            if (s0cVar != null) {
                if (!s0cVar.p()) {
                    a1cVar.m1();
                    return;
                }
                a1cVar.r1.N(true);
                gb9 gb9Var = a1cVar.P1;
                gb9Var.h = true;
                if (a) {
                    gb9Var.L(0);
                } else {
                    gb9Var.L(36);
                }
                a1cVar.P1.start();
                if (a1cVar.O1) {
                    s0c s0cVar2 = a1cVar.r1;
                    float f = 0.0f;
                    if (s0cVar2 != null && s0cVar2.a()) {
                        a1cVar.T1.setVisibility(0);
                        a1cVar.T1.a(a1cVar.p1);
                    } else {
                        a1cVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = a1cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        a1cVar.R1.cancel();
                    }
                    float f2 = a1cVar.q1;
                    if (a1cVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    a1cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new yjb(this, (byte) 5));
                    a1cVar.R1.addListener(new kcb(this, (byte) 11));
                    a1cVar.R1.setDuration(250L);
                    a1cVar.R1.setInterpolator(f73.f);
                    a1cVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = a1cVar.D1;
            if ((obj2 instanceof e7d) && (file = ((e7d) obj2).e) != null) {
                wu6 wu6Var = new wu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                wu6Var.b = false;
                wu6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(wu6Var);
                PhotoViewer.r0().T1(a1cVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new o0c(this, wu6Var), null);
            }
        }
    }
}
