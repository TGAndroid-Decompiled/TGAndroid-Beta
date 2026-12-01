package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class evb extends d6 {
    public final pvb a;

    public evb(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        pvb pvbVar = this.a;
        if (i == -1) {
            if (pvbVar.Q0(true)) {
                pvbVar.O0(false);
            }
        } else if (i >= 1 && i <= 3) {
            pvbVar.c1(i, true);
        } else if (i == 4) {
            if (pvbVar.x) {
                zsb.t1(false);
            }
            xsb xsbVar = pvbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = pvbVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            xsbVar.o = str2;
            xsbVar.p = pvbVar.n1;
            xsbVar.q = pvbVar.G1;
            if (((int) xsbVar.j) == 0) {
                xsbVar.j = 4294967296L;
            }
            if (((int) xsbVar.k) == 0) {
                xsbVar.k = 4294967296L;
            }
            if (((int) xsbVar.l) == 0) {
                xsbVar.l = 4294967296L;
            }
            if (((int) xsbVar.m) == 0) {
                xsbVar.m = 4294967296L;
            }
            pvbVar.a1();
            kr7.e().n(pvbVar, kr7.h4);
            zsb.x1(pvbVar.g0, true, false, false, true, false);
            zsb.o();
            kr7.e().k(kr7.w4, pvbVar.g0, Boolean.valueOf(pvbVar.h0), null, -1);
            pvbVar.finishFragment();
        } else if (i == 5) {
            if (pvbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (pvbVar.H1) {
                    sb.append("blur");
                }
                if (pvbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = pvbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) pvbVar).currentAccount;
                    sb2.append(fg7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = m00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof l1d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = pvbVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    l1d l1dVar = new l1d(str, pvbVar.b1, pvbVar.d1, pvbVar.e1, pvbVar.f1, pvbVar.j1, pvbVar.n1, pvbVar.G1);
                    l1dVar.g = tL_wallPaper2;
                    b = l1dVar.b();
                } else {
                    boolean z = r11.a;
                    return;
                }
                pvbVar.showDialog(new cvb(this, pvbVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (sja.R <= 3) {
                sja.R = 10;
                SharedPreferences.Editor edit = fg7.e1().edit();
                int i3 = sja.R + 1;
                sja.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = pvbVar.r1.b();
            hvb hvbVar = pvbVar.r1;
            if (hvbVar != null) {
                if (!hvbVar.A()) {
                    pvbVar.k1();
                    return;
                }
                pvbVar.r1.K(true);
                o69 o69Var = pvbVar.P1;
                o69Var.h = true;
                if (b2) {
                    o69Var.K(0);
                } else {
                    o69Var.K(36);
                }
                pvbVar.P1.start();
                if (pvbVar.O1) {
                    hvb hvbVar2 = pvbVar.r1;
                    float f = 0.0f;
                    if (hvbVar2 != null && hvbVar2.b()) {
                        pvbVar.T1.setVisibility(0);
                        pvbVar.T1.a(pvbVar.p1);
                    } else {
                        pvbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = pvbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        pvbVar.R1.cancel();
                    }
                    float f2 = pvbVar.q1;
                    if (pvbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    pvbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new jia(this, (byte) 27));
                    pvbVar.R1.addListener(new neb(this, (byte) 3));
                    pvbVar.R1.setDuration(250L);
                    pvbVar.R1.setInterpolator(q53.f);
                    pvbVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = pvbVar.D1;
            if ((obj2 instanceof m1d) && (file = ((m1d) obj2).e) != null) {
                rr6 rr6Var = new rr6(0, file.getAbsolutePath(), 0, false, 0, 0);
                rr6Var.b = false;
                rr6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(rr6Var);
                PhotoViewer.r0().T1(pvbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new dvb(this, rr6Var), null);
            }
        }
    }
}
