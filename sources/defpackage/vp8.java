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
import org.telegram.ui.b0;
import org.telegram.ui.v;
import org.telegram.ui.z;
public final class vp8 implements Runnable {
    public final byte a;
    public final Object b;

    public vp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        eu1 eu1Var;
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wp8) obj).d0.P.f();
                return;
            case 1:
                ((ut8) obj).invalidate();
                return;
            case 2:
                m11 m11Var = (m11) obj;
                PhotoViewer photoViewer = (PhotoViewer) m11Var.d;
                long j = m11Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = m11Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                m11Var.c = null;
                return;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) ((yl3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        an.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    return;
                }
                return;
            case 4:
                rx1 rx1Var = ((ms8) obj).V2.n4;
                if (rx1Var != null && (eu1Var = rx1Var.e0) != null) {
                    eu1Var.u1();
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((ah8) ((j58) obj).b).c;
                photoViewer3.K2 = false;
                rle rleVar = photoViewer3.J2;
                if (rleVar != null) {
                    rleVar.g0();
                }
                photoViewer3.L2 = null;
                return;
            case 6:
                PhotoViewer photoViewer4 = ((mr8) obj).a;
                photoViewer4.K2 = false;
                rle rleVar2 = photoViewer4.J2;
                if (rleVar2 != null) {
                    rleVar2.g0();
                }
                photoViewer4.L2 = null;
                return;
            case 7:
                PhotoViewer photoViewer5 = ((v) ((j58) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                return;
            case 8:
                PhotoViewer photoViewer6 = ((ps8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    return;
                }
                return;
            case 9:
                ((pt8) obj).y.e(true);
                return;
            case 10:
                ((tt8) obj).d = true;
                return;
            case 11:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = g19.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                if (!photoViewer7.s) {
                    i = an.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = g19.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                if (!photoViewer8.s) {
                    i2 = an.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 12:
                ((fu8) obj).h = null;
                return;
            case 13:
                fu8 fu8Var = (fu8) ((us4) obj).c;
                fu8Var.d.p0(fu8Var.e, false);
                return;
            case 14:
                ht8 ht8Var = (ht8) obj;
                if (ht8Var.y) {
                    ht8Var.h("pollPosition();");
                }
                if (ht8Var.K) {
                    an.i3(ht8Var.P, 500L);
                    return;
                }
                return;
            case 15:
                rh3 rh3Var = (rh3) obj;
                ArrayList arrayList = (ArrayList) rh3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    hv8 hv8Var = (hv8) arrayList.get(i5);
                    mu4 mu4Var = hv8Var.e;
                    if (mu4Var != null && hv8Var.c == 1 && mu4Var.i && !mu4Var.O) {
                        if (!mu4Var.d && mu4Var.b.y() && Settings.canDrawOverlays(mu4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != mu4Var.h) {
                            mu4Var.m();
                            mu4Var.a();
                        }
                    }
                }
                rh3Var.d();
                return;
            case 16:
                ((ev8) obj).e0();
                return;
            case 17:
                hv8 hv8Var2 = (hv8) obj;
                if (hv8Var2.c == 1) {
                    hv8Var2.a.p0();
                    return;
                }
                return;
            case 18:
                ((tw8) obj).u--;
                return;
            case 19:
                ((lx8) obj).f();
                return;
            case 20:
                an.J3(((tx8) obj).a);
                return;
            case 21:
                ((w19) ((t19) obj).c).z0();
                return;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new zp5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                return;
            case 23:
                d39 d39Var = (d39) obj;
                int size = 1073741823 - (1073741823 % d39Var.i3.size());
                xh6 xh6Var = d39Var.j3;
                d39Var.w3 = size;
                xh6Var.g1(size, (d39Var.getMeasuredHeight() - d39Var.getChildAt(0).getMeasuredHeight()) >> 1);
                d39Var.I1(null, false);
                return;
            case 24:
                q59 q59Var = (q59) obj;
                hg6 hg6Var = q59Var.f;
                if (q59Var.b == 0) {
                    q59Var.c = true;
                    hg6Var.e(vf6.ON_PAUSE);
                }
                if (q59Var.a == 0 && q59Var.c) {
                    hg6Var.e(vf6.ON_STOP);
                    q59Var.d = true;
                    return;
                }
                return;
            case 25:
                RectF rectF = ProfileActivity.o7;
                ((z69) obj).a(0);
                return;
            case 26:
                a79 a79Var = (a79) obj;
                a79Var.Z0(a79Var.getTabProgress());
                return;
            case 27:
                e79 e79Var = (e79) obj;
                e79Var.G.getNotificationCenter().j(e79Var.F);
                return;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) ((pga) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    o79 o79Var = profileActivity.r0;
                    while (o79Var.H0.k(i2) != o79Var.getRealCount() - 1) {
                        i2++;
                    }
                    o79Var.x(i2, true);
                    return;
                }
                return;
            default:
                ProfileActivity profileActivity2 = ((i89) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().y5(profileActivity2.h1, 0, true, new at2(profileActivity2, true, (byte) 1));
                return;
        }
    }
}
