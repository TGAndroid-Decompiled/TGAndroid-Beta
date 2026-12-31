package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;
import org.telegram.ui.w;
import org.telegram.ui.y;
public final class ke8 implements Runnable {
    public final byte a;
    public final Object b;

    public ke8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        xr1 xr1Var;
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pe8 pe8Var = (pe8) ((wn0) obj).c;
                pe8Var.n0(pe8Var.T.getSearchField());
                return;
            case 1:
                ((le8) obj).d0.P.f();
                return;
            case 2:
                ((gi8) obj).invalidate();
                return;
            case 3:
                a01 a01Var = (a01) obj;
                PhotoViewer photoViewer = (PhotoViewer) a01Var.e;
                long j = a01Var.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = a01Var.c;
                    photoViewer.l8 = j2;
                    if (photoViewer.k8 != j2) {
                        photoViewer.k8 = -1L;
                    }
                }
                a01Var.d = null;
                return;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) ((kh3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        pm.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    return;
                }
                return;
            case 5:
                wu1 wu1Var = ((ah8) obj).V2.n4;
                if (wu1Var != null && (xr1Var = wu1Var.e0) != null) {
                    xr1Var.v1();
                    return;
                }
                return;
            case 6:
                PhotoViewer photoViewer3 = (PhotoViewer) ((j68) ((eu7) obj).b).c;
                photoViewer3.K2 = false;
                bof bofVar = photoViewer3.J2;
                if (bofVar != null) {
                    bofVar.g0();
                }
                photoViewer3.L2 = null;
                return;
            case 7:
                PhotoViewer photoViewer4 = ((ng8) obj).a;
                photoViewer4.K2 = false;
                bof bofVar2 = photoViewer4.J2;
                if (bofVar2 != null) {
                    bofVar2.g0();
                }
                photoViewer4.L2 = null;
                return;
            case 8:
                PhotoViewer photoViewer5 = ((s) ((eu7) obj).b).r;
                photoViewer5.y7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                return;
            case 9:
                PhotoViewer photoViewer6 = ((dh8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    return;
                }
                return;
            case 10:
                ((ci8) obj).y.e(true);
                return;
            case 11:
                ((fi8) obj).d = true;
                return;
            case 12:
                w wVar = (w) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = qp8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = wVar.a;
                if (!photoViewer7.s) {
                    i = pm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) wVar.a.S0.getLayoutParams();
                int E2 = qp8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = wVar.a;
                if (!photoViewer8.s) {
                    i2 = pm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 13:
                ((ri8) obj).h = null;
                return;
            case 14:
                ri8 ri8Var = (ri8) ((oj3) obj).c;
                ri8Var.d.p0(ri8Var.e, false);
                return;
            case 15:
                uh8 uh8Var = (uh8) obj;
                if (uh8Var.y) {
                    uh8Var.g("pollPosition();");
                }
                if (uh8Var.K) {
                    pm.i3(uh8Var.P, 500L);
                    return;
                }
                return;
            case 16:
                gd3 gd3Var = (gd3) obj;
                ArrayList arrayList = (ArrayList) gd3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    vj8 vj8Var = (vj8) arrayList.get(i5);
                    do4 do4Var = vj8Var.e;
                    if (do4Var != null && vj8Var.c == 1 && do4Var.i && !do4Var.O) {
                        if (!do4Var.d && do4Var.b.x() && Settings.canDrawOverlays(do4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != do4Var.h) {
                            do4Var.m();
                            do4Var.a();
                        }
                    }
                }
                gd3Var.d();
                return;
            case 17:
                ((sj8) obj).f0();
                return;
            case 18:
                vj8 vj8Var2 = (vj8) obj;
                if (vj8Var2.c == 1) {
                    vj8Var2.a.k0();
                    return;
                }
                return;
            case 19:
                ((hl8) obj).u--;
                return;
            case 20:
                ((zl8) obj).f();
                return;
            case 21:
                pm.J3(((hm8) obj).a);
                return;
            case 22:
                ((gq8) ((dq8) obj).c).y0();
                return;
            case 23:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                premiumPreviewFragment.showDialog(new lh5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                return;
            case 24:
                kr8 kr8Var = (kr8) obj;
                int size = 1073741823 - (1073741823 % kr8Var.i3.size());
                l86 l86Var = kr8Var.j3;
                kr8Var.w3 = size;
                l86Var.g1(size, (kr8Var.getMeasuredHeight() - kr8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                kr8Var.I1(null, false);
                return;
            case 25:
                ((deb) obj).r();
                return;
            case 26:
                tt8 tt8Var = (tt8) obj;
                y66 y66Var = tt8Var.f;
                if (tt8Var.b == 0) {
                    tt8Var.c = true;
                    y66Var.e(m66.ON_PAUSE);
                }
                if (tt8Var.a == 0 && tt8Var.c) {
                    y66Var.e(m66.ON_STOP);
                    tt8Var.d = true;
                    return;
                }
                return;
            case 27:
                RectF rectF = ProfileActivity.o7;
                ((hu8) obj).a(0);
                return;
            case 28:
                dv8 dv8Var = (dv8) obj;
                dv8Var.a1(dv8Var.getTabProgress());
                return;
            default:
                hv8 hv8Var = (hv8) obj;
                hv8Var.G.getNotificationCenter().j(hv8Var.F);
                return;
        }
    }
}
