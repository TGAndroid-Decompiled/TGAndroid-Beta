package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class cub extends d6 {
    public final nub a;

    public cub(nub nubVar) {
        this.a = nubVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        nub nubVar = this.a;
        if (i == -1) {
            if (nubVar.Q0(true)) {
                nubVar.O0(false);
            }
        } else if (i >= 1 && i <= 3) {
            nubVar.c1(i, true);
        } else if (i == 4) {
            if (nubVar.x) {
                xrb.t1(false);
            }
            vrb vrbVar = nubVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = nubVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            vrbVar.o = str2;
            vrbVar.p = nubVar.n1;
            vrbVar.q = nubVar.G1;
            if (((int) vrbVar.j) == 0) {
                vrbVar.j = 4294967296L;
            }
            if (((int) vrbVar.k) == 0) {
                vrbVar.k = 4294967296L;
            }
            if (((int) vrbVar.l) == 0) {
                vrbVar.l = 4294967296L;
            }
            if (((int) vrbVar.m) == 0) {
                vrbVar.m = 4294967296L;
            }
            nubVar.a1();
            lq7.e().n(nubVar, lq7.h4);
            xrb.x1(nubVar.g0, true, false, false, true, false);
            xrb.o();
            lq7.e().k(lq7.w4, nubVar.g0, Boolean.valueOf(nubVar.h0), null, -1);
            nubVar.finishFragment();
        } else if (i == 5) {
            if (nubVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (nubVar.H1) {
                    sb.append("blur");
                }
                if (nubVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = nubVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) nubVar).currentAccount;
                    sb2.append(ef7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = b00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof l0d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = nubVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    l0d l0dVar = new l0d(str, nubVar.b1, nubVar.d1, nubVar.e1, nubVar.f1, nubVar.j1, nubVar.n1, nubVar.G1);
                    l0dVar.g = tL_wallPaper2;
                    b = l0dVar.b();
                } else {
                    boolean z = g11.a;
                    return;
                }
                nubVar.showDialog(new aub(this, nubVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (qia.R <= 3) {
                qia.R = 10;
                SharedPreferences.Editor edit = ef7.e1().edit();
                int i3 = qia.R + 1;
                qia.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = nubVar.r1.a();
            fub fubVar = nubVar.r1;
            if (fubVar != null) {
                if (!fubVar.s()) {
                    nubVar.k1();
                    return;
                }
                nubVar.r1.w(true);
                p59 p59Var = nubVar.P1;
                p59Var.h = true;
                if (a) {
                    p59Var.K(0);
                } else {
                    p59Var.K(36);
                }
                nubVar.P1.start();
                if (nubVar.O1) {
                    fub fubVar2 = nubVar.r1;
                    float f = 0.0f;
                    if (fubVar2 != null && fubVar2.a()) {
                        nubVar.T1.setVisibility(0);
                        nubVar.T1.a(nubVar.p1);
                    } else {
                        nubVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = nubVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nubVar.R1.cancel();
                    }
                    float f2 = nubVar.q1;
                    if (nubVar.r1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    nubVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new opa(this, (byte) 23));
                    nubVar.R1.addListener(new mqb(this, (byte) 1));
                    nubVar.R1.setDuration(250L);
                    nubVar.R1.setInterpolator(v43.f);
                    nubVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = nubVar.D1;
            if ((obj2 instanceof m0d) && (file = ((m0d) obj2).e) != null) {
                uq6 uq6Var = new uq6(0, file.getAbsolutePath(), 0, false, 0, 0);
                uq6Var.b = false;
                uq6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(uq6Var);
                PhotoViewer.r0().T1(nubVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new bub(this, uq6Var), null);
            }
        }
    }
}
