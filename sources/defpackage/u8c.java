package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class u8c extends d6 {
    public final f9c a;

    public u8c(f9c f9cVar) {
        this.a = f9cVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        f9c f9cVar = this.a;
        if (i == -1) {
            if (f9cVar.Z0(true)) {
                f9cVar.X0(false);
            }
        } else if (i >= 1 && i <= 3) {
            f9cVar.l1(i, true);
        } else if (i == 4) {
            if (f9cVar.x) {
                j6c.t1(false);
            }
            h6c h6cVar = f9cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = f9cVar.b1;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            h6cVar.o = str2;
            h6cVar.p = f9cVar.q1;
            h6cVar.q = f9cVar.J1;
            if (((int) h6cVar.j) == 0) {
                h6cVar.j = 4294967296L;
            }
            if (((int) h6cVar.k) == 0) {
                h6cVar.k = 4294967296L;
            }
            if (((int) h6cVar.l) == 0) {
                h6cVar.l = 4294967296L;
            }
            if (((int) h6cVar.m) == 0) {
                h6cVar.m = 4294967296L;
            }
            f9cVar.j1();
            v18.e().n(f9cVar, v18.j4);
            j6c.x1(f9cVar.j0, true, false, false, true, false);
            j6c.o();
            v18.e().k(v18.y4, f9cVar.j0, Boolean.valueOf(f9cVar.k0), null, -1);
            f9cVar.finishFragment();
        } else if (i == 5) {
            if (f9cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (f9cVar.K1) {
                    sb.append("blur");
                }
                if (f9cVar.J1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = f9cVar.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) f9cVar).currentAccount;
                    sb2.append(ep7.s1(i2).S2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = y40.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof lhd) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = f9cVar.b1;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    lhd lhdVar = new lhd(str, f9cVar.e1, f9cVar.g1, f9cVar.h1, f9cVar.i1, f9cVar.m1, f9cVar.q1, f9cVar.J1);
                    lhdVar.g = tL_wallPaper2;
                    b = lhdVar.b();
                } else {
                    boolean z = g31.a;
                    return;
                }
                f9cVar.showDialog(new s8c(this, f9cVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (hwa.R <= 3) {
                hwa.R = 10;
                SharedPreferences.Editor edit = ep7.e1().edit();
                int i3 = hwa.R + 1;
                hwa.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = f9cVar.u1.a();
            x8c x8cVar = f9cVar.u1;
            if (x8cVar != null) {
                if (!x8cVar.i()) {
                    f9cVar.t1();
                    return;
                }
                f9cVar.u1.m(true);
                bi9 bi9Var = f9cVar.S1;
                bi9Var.h = true;
                if (a) {
                    bi9Var.L(0);
                } else {
                    bi9Var.L(36);
                }
                f9cVar.S1.start();
                if (f9cVar.R1) {
                    x8c x8cVar2 = f9cVar.u1;
                    float f = 0.0f;
                    if (x8cVar2 != null && x8cVar2.a()) {
                        f9cVar.W1.setVisibility(0);
                        f9cVar.W1.a(f9cVar.s1);
                    } else {
                        f9cVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = f9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        f9cVar.U1.cancel();
                    }
                    float f2 = f9cVar.t1;
                    if (f9cVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    f9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(this, (byte) 6));
                    f9cVar.U1.addListener(new ckb(this, (byte) 11));
                    f9cVar.U1.setDuration(250L);
                    f9cVar.U1.setInterpolator(i83.f);
                    f9cVar.U1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = f9cVar.G1;
            if ((obj2 instanceof mhd) && (file = ((mhd) obj2).e) != null) {
                p07 p07Var = new p07(0, file.getAbsolutePath(), 0, false, 0, 0);
                p07Var.b = false;
                p07Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(p07Var);
                PhotoViewer.q0().T1(f9cVar.getParentActivity(), null, null);
                PhotoViewer.q0().o1(arrayList, 0, 3, false, new t8c(this, p07Var), null);
            }
        }
    }
}
