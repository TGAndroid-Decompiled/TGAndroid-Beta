package defpackage;

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.v;
import org.telegram.ui.z;
public final class pr8 implements Runnable {
    public final byte a;
    public final Object b;

    public pr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = ((dq8) obj).a;
                photoViewer.K2 = false;
                b0d b0dVar = photoViewer.J2;
                if (b0dVar != null) {
                    b0dVar.g0();
                }
                photoViewer.L2 = null;
                return;
            case 1:
                PhotoViewer photoViewer2 = ((v) ((ra8) obj).b).r;
                photoViewer2.u7.e();
                Runnable runnable = photoViewer2.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer2.r4 = null;
                }
                photoViewer2.H1(true);
                return;
            case 2:
                PhotoViewer photoViewer3 = ((gr8) obj).b;
                Runnable runnable2 = photoViewer3.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer3.r4 = null;
                    return;
                }
                return;
            case 3:
                ((gs8) obj).y.e(true);
                return;
            case 4:
                ((ks8) obj).d = true;
                return;
            case 5:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = wz8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer4 = zVar.a;
                if (!photoViewer4.s) {
                    i = cm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer4.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = wz8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer5 = zVar.a;
                if (!photoViewer5.s) {
                    i2 = cm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer5.S0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 6:
                ((ws8) obj).h = null;
                return;
            case 7:
                ws8 ws8Var = (ws8) ((lu4) obj).c;
                ws8Var.d.p0(ws8Var.e, false);
                return;
            case 8:
                yr8 yr8Var = (yr8) obj;
                if (yr8Var.y) {
                    yr8Var.h("pollPosition();");
                }
                if (yr8Var.K) {
                    cm.g3(yr8Var.P, 500L);
                    return;
                }
                return;
            case 9:
                vg3 vg3Var = (vg3) obj;
                ArrayList arrayList = (ArrayList) vg3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    zt8 zt8Var = (zt8) arrayList.get(i5);
                    nt4 nt4Var = zt8Var.e;
                    if (nt4Var != null && zt8Var.c == 1 && nt4Var.i && !nt4Var.O) {
                        if (!nt4Var.d && nt4Var.b.t() && Settings.canDrawOverlays(nt4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != nt4Var.h) {
                            nt4Var.m();
                            nt4Var.a();
                        }
                    }
                }
                vg3Var.d();
                return;
            case 10:
                ((wt8) obj).e0();
                return;
            case 11:
                zt8 zt8Var2 = (zt8) obj;
                if (zt8Var2.c == 1) {
                    zt8Var2.a.h0();
                    return;
                }
                return;
            case 12:
                ((lv8) obj).u--;
                return;
            case 13:
                ((dw8) obj).f();
                return;
            case 14:
                cm.H3(((lw8) obj).a);
                return;
            case 15:
                ((m09) ((j09) obj).c).x0();
                return;
            case 16:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new bp5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                return;
            case 17:
                u19 u19Var = (u19) obj;
                int size = 1073741823 - (1073741823 % u19Var.j3.size());
                ug6 ug6Var = u19Var.k3;
                u19Var.x3 = size;
                ug6Var.g1(size, (u19Var.getMeasuredHeight() - u19Var.getChildAt(0).getMeasuredHeight()) >> 1);
                u19Var.G1(null, false);
                return;
            case 18:
                ((gtb) obj).r();
                return;
            case 19:
                g49 g49Var = (g49) obj;
                gf6 gf6Var = g49Var.f;
                if (g49Var.b == 0) {
                    g49Var.c = true;
                    gf6Var.e(ue6.ON_PAUSE);
                }
                if (g49Var.a == 0 && g49Var.c) {
                    gf6Var.e(ue6.ON_STOP);
                    g49Var.d = true;
                    return;
                }
                return;
            case 20:
                RectF rectF = ProfileActivity.v7;
                ((t49) obj).a(0);
                return;
            case 21:
                s59 s59Var = (s59) obj;
                s59Var.Y0(s59Var.getTabProgress());
                return;
            case 22:
                v59 v59Var = (v59) obj;
                v59Var.G.getNotificationCenter().j(v59Var.F);
                return;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) ((gfa) obj).c;
                if (profileActivity.w5 != 1.0f) {
                    e69 e69Var = profileActivity.r0;
                    while (e69Var.H0.k(i2) != e69Var.getRealCount() - 1) {
                        i2++;
                    }
                    e69Var.x(i2, true);
                    return;
                }
                return;
            case 24:
                ProfileActivity profileActivity2 = ((z69) obj).b;
                RectF rectF2 = ProfileActivity.v7;
                profileActivity2.getMessagesController().s5(profileActivity2.h1, 0, true, new es2(profileActivity2, true, (byte) 1));
                return;
            case 25:
                ((w79) obj).c();
                return;
            case 26:
                ((n89) obj).a();
                return;
            case 27:
                k89 k89Var = (k89) obj;
                k89Var.f.add(k89Var.c);
                k89Var.a();
                return;
            case 28:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            default:
                ((ab9) obj).invalidate();
                return;
        }
    }
}
