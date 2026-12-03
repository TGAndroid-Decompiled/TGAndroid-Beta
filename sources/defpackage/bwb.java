package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class bwb extends d6 {
    public final mwb a;

    public bwb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        mwb mwbVar = this.a;
        if (i == -1) {
            if (mwbVar.R0(true)) {
                mwbVar.P0(false);
            }
        } else if (i >= 1 && i <= 3) {
            mwbVar.d1(i, true);
        } else if (i == 4) {
            if (mwbVar.x) {
                wtb.t1(false);
            }
            utb utbVar = mwbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = mwbVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            utbVar.o = str2;
            utbVar.p = mwbVar.n1;
            utbVar.q = mwbVar.G1;
            if (((int) utbVar.j) == 0) {
                utbVar.j = 4294967296L;
            }
            if (((int) utbVar.k) == 0) {
                utbVar.k = 4294967296L;
            }
            if (((int) utbVar.l) == 0) {
                utbVar.l = 4294967296L;
            }
            if (((int) utbVar.m) == 0) {
                utbVar.m = 4294967296L;
            }
            mwbVar.b1();
            ds7.e().n(mwbVar, ds7.h4);
            wtb.x1(mwbVar.g0, true, false, false, true, false);
            wtb.o();
            ds7.e().k(ds7.w4, mwbVar.g0, Boolean.valueOf(mwbVar.h0), null, -1);
            mwbVar.finishFragment();
        } else if (i == 5) {
            if (mwbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (mwbVar.H1) {
                    sb.append("blur");
                }
                if (mwbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = mwbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) mwbVar).currentAccount;
                    sb2.append(yg7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = z00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof n2d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = mwbVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    n2d n2dVar = new n2d(str, mwbVar.b1, mwbVar.d1, mwbVar.e1, mwbVar.f1, mwbVar.j1, mwbVar.n1, mwbVar.G1);
                    n2dVar.g = tL_wallPaper2;
                    b = n2dVar.b();
                } else {
                    boolean z = d21.a;
                    return;
                }
                mwbVar.showDialog(new zvb(this, mwbVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (lka.Q <= 3) {
                lka.Q = 10;
                SharedPreferences.Editor edit = yg7.e1().edit();
                int i3 = lka.Q + 1;
                lka.Q = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = mwbVar.r1.b();
            ewb ewbVar = mwbVar.r1;
            if (ewbVar != null) {
                if (!ewbVar.p()) {
                    mwbVar.l1();
                    return;
                }
                mwbVar.r1.E(true);
                k79 k79Var = mwbVar.P1;
                k79Var.h = true;
                if (b2) {
                    k79Var.L(0);
                } else {
                    k79Var.L(36);
                }
                mwbVar.P1.start();
                if (mwbVar.O1) {
                    ewb ewbVar2 = mwbVar.r1;
                    float f = 0.0f;
                    if (ewbVar2 != null && ewbVar2.b()) {
                        mwbVar.T1.setVisibility(0);
                        mwbVar.T1.a(mwbVar.p1);
                    } else {
                        mwbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = mwbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        mwbVar.R1.cancel();
                    }
                    float f2 = mwbVar.q1;
                    if (mwbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    mwbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new cja(this, (byte) 27));
                    mwbVar.R1.addListener(new jfb(this, (byte) 3));
                    mwbVar.R1.setDuration(250L);
                    mwbVar.R1.setInterpolator(j63.f);
                    mwbVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = mwbVar.D1;
            if ((obj2 instanceof o2d) && (file = ((o2d) obj2).e) != null) {
                ks6 ks6Var = new ks6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ks6Var.b = false;
                ks6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ks6Var);
                PhotoViewer.r0().T1(mwbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new awb(this, ks6Var), null);
            }
        }
    }
}
