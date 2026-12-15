package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class e0c extends d6 {
    public final p0c a;

    public e0c(p0c p0cVar) {
        this.a = p0cVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        p0c p0cVar = this.a;
        if (i == -1) {
            if (p0cVar.S0(true)) {
                p0cVar.Q0(false);
            }
        } else if (i >= 1 && i <= 3) {
            p0cVar.e1(i, true);
        } else if (i == 4) {
            if (p0cVar.x) {
                vxb.t1(false);
            }
            txb txbVar = p0cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = p0cVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            txbVar.o = str2;
            txbVar.p = p0cVar.n1;
            txbVar.q = p0cVar.G1;
            if (((int) txbVar.j) == 0) {
                txbVar.j = 4294967296L;
            }
            if (((int) txbVar.k) == 0) {
                txbVar.k = 4294967296L;
            }
            if (((int) txbVar.l) == 0) {
                txbVar.l = 4294967296L;
            }
            if (((int) txbVar.m) == 0) {
                txbVar.m = 4294967296L;
            }
            p0cVar.c1();
            ov7.e().n(p0cVar, ov7.j4);
            vxb.x1(p0cVar.g0, true, false, false, true, false);
            vxb.o();
            ov7.e().k(ov7.y4, p0cVar.g0, Boolean.valueOf(p0cVar.h0), null, -1);
            p0cVar.finishFragment();
        } else if (i == 5) {
            if (p0cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (p0cVar.H1) {
                    sb.append("blur");
                }
                if (p0cVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = p0cVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) p0cVar).currentAccount;
                    sb2.append(ij7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder m = o40.m(b, "?mode=");
                        m.append(sb.toString());
                        b = m.toString();
                    }
                } else if (obj instanceof p6d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = p0cVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    p6d p6dVar = new p6d(str, p0cVar.b1, p0cVar.d1, p0cVar.e1, p0cVar.f1, p0cVar.j1, p0cVar.n1, p0cVar.G1);
                    p6dVar.g = tL_wallPaper2;
                    b = p6dVar.b();
                } else {
                    boolean z = o21.a;
                    return;
                }
                p0cVar.showDialog(new c0c(this, p0cVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (doa.R <= 3) {
                doa.R = 10;
                SharedPreferences.Editor edit = ij7.e1().edit();
                int i3 = doa.R + 1;
                doa.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = p0cVar.r1.a();
            h0c h0cVar = p0cVar.r1;
            if (h0cVar != null) {
                if (!h0cVar.p()) {
                    p0cVar.m1();
                    return;
                }
                p0cVar.r1.N(true);
                ab9 ab9Var = p0cVar.P1;
                ab9Var.h = true;
                if (a) {
                    ab9Var.L(0);
                } else {
                    ab9Var.L(36);
                }
                p0cVar.P1.start();
                if (p0cVar.O1) {
                    h0c h0cVar2 = p0cVar.r1;
                    float f = 0.0f;
                    if (h0cVar2 != null && h0cVar2.a()) {
                        p0cVar.T1.setVisibility(0);
                        p0cVar.T1.a(p0cVar.p1);
                    } else {
                        p0cVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = p0cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        p0cVar.R1.cancel();
                    }
                    float f2 = p0cVar.q1;
                    if (p0cVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    p0cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new mjb(this, (byte) 5));
                    p0cVar.R1.addListener(new ecb(this, (byte) 11));
                    p0cVar.R1.setDuration(250L);
                    p0cVar.R1.setInterpolator(f73.f);
                    p0cVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = p0cVar.D1;
            if ((obj2 instanceof q6d) && (file = ((q6d) obj2).e) != null) {
                qu6 qu6Var = new qu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                qu6Var.b = false;
                qu6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qu6Var);
                PhotoViewer.r0().T1(p0cVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new d0c(this, qu6Var), null);
            }
        }
    }
}
