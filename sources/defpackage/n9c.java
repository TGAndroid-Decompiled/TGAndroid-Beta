package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class n9c extends d6 {
    public final y9c a;

    public n9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        y9c y9cVar = this.a;
        if (i == -1) {
            if (y9cVar.Z0(true)) {
                y9cVar.X0(false);
            }
        } else if (i >= 1 && i <= 3) {
            y9cVar.l1(i, true);
        } else if (i == 4) {
            if (y9cVar.x) {
                d7c.u1(false);
            }
            b7c b7cVar = y9cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = y9cVar.b1;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            b7cVar.o = str2;
            b7cVar.p = y9cVar.q1;
            b7cVar.q = y9cVar.J1;
            if (((int) b7cVar.j) == 0) {
                b7cVar.j = 4294967296L;
            }
            if (((int) b7cVar.k) == 0) {
                b7cVar.k = 4294967296L;
            }
            if (((int) b7cVar.l) == 0) {
                b7cVar.l = 4294967296L;
            }
            if (((int) b7cVar.m) == 0) {
                b7cVar.m = 4294967296L;
            }
            y9cVar.j1();
            v28.e().n(y9cVar, v28.n4);
            d7c.y1(y9cVar.j0, true, false, false, true, false);
            d7c.o();
            v28.e().k(v28.C4, y9cVar.j0, Boolean.valueOf(y9cVar.k0), null, -1);
            y9cVar.finishFragment();
        } else if (i == 5) {
            if (y9cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (y9cVar.K1) {
                    sb.append("blur");
                }
                if (y9cVar.J1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = y9cVar.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) y9cVar).currentAccount;
                    sb2.append(cq7.w1(i2).S2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = y50.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof qid) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = y9cVar.b1;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    qid qidVar = new qid(str, y9cVar.e1, y9cVar.g1, y9cVar.h1, y9cVar.i1, y9cVar.m1, y9cVar.q1, y9cVar.J1);
                    qidVar.g = tL_wallPaper2;
                    b = qidVar.b();
                } else {
                    boolean z = e41.a;
                    return;
                }
                y9cVar.showDialog(new l9c(this, y9cVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (xwa.Q <= 3) {
                xwa.Q = 10;
                SharedPreferences.Editor edit = cq7.g1().edit();
                int i3 = xwa.Q + 1;
                xwa.Q = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = y9cVar.u1.a();
            q9c q9cVar = y9cVar.u1;
            if (q9cVar != null) {
                if (!q9cVar.o()) {
                    y9cVar.t1();
                    return;
                }
                y9cVar.u1.u(true);
                vi9 vi9Var = y9cVar.S1;
                vi9Var.h = true;
                if (a) {
                    vi9Var.L(0);
                } else {
                    vi9Var.L(36);
                }
                y9cVar.S1.start();
                if (y9cVar.R1) {
                    q9c q9cVar2 = y9cVar.u1;
                    float f = 0.0f;
                    if (q9cVar2 != null && q9cVar2.a()) {
                        y9cVar.W1.setVisibility(0);
                        y9cVar.W1.a(y9cVar.s1);
                    } else {
                        y9cVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = y9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y9cVar.U1.cancel();
                    }
                    float f2 = y9cVar.t1;
                    if (y9cVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    y9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(this, (byte) 8));
                    y9cVar.U1.addListener(new rhb(this, (byte) 13));
                    y9cVar.U1.setDuration(250L);
                    y9cVar.U1.setInterpolator(k93.f);
                    y9cVar.U1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = y9cVar.G1;
            if ((obj2 instanceof rid) && (file = ((rid) obj2).e) != null) {
                l17 l17Var = new l17(0, file.getAbsolutePath(), 0, false, 0, 0);
                l17Var.b = false;
                l17Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(l17Var);
                PhotoViewer.r0().U1(y9cVar.getParentActivity(), null, null);
                PhotoViewer.r0().p1(arrayList, 0, 3, false, new m9c(this, l17Var), null);
            }
        }
    }
}
