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
public final class aq8 implements Runnable {
    public final byte a;
    public final Object b;

    public aq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        lu1 lu1Var;
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bq8) obj).d0.P.f();
                return;
            case 1:
                ((yt8) obj).invalidate();
                return;
            case 2:
                s11 s11Var = (s11) obj;
                PhotoViewer photoViewer = (PhotoViewer) s11Var.d;
                long j = s11Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = s11Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                s11Var.c = null;
                return;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) ((fm3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        cn.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    return;
                }
                return;
            case 4:
                yx1 yx1Var = ((rs8) obj).V2.n4;
                if (yx1Var != null && (lu1Var = yx1Var.e0) != null) {
                    lu1Var.u1();
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((fh8) ((o58) obj).b).c;
                photoViewer3.K2 = false;
                m2d m2dVar = photoViewer3.J2;
                if (m2dVar != null) {
                    m2dVar.g0();
                }
                photoViewer3.L2 = null;
                return;
            case 6:
                PhotoViewer photoViewer4 = ((rr8) obj).a;
                photoViewer4.K2 = false;
                m2d m2dVar2 = photoViewer4.J2;
                if (m2dVar2 != null) {
                    m2dVar2.g0();
                }
                photoViewer4.L2 = null;
                return;
            case 7:
                PhotoViewer photoViewer5 = ((v) ((o58) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                return;
            case 8:
                PhotoViewer photoViewer6 = ((us8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    return;
                }
                return;
            case 9:
                ((tt8) obj).y.e(true);
                return;
            case 10:
                ((xt8) obj).d = true;
                return;
            case 11:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = j19.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                if (!photoViewer7.s) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = j19.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                if (!photoViewer8.s) {
                    i2 = cn.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 12:
                ((ju8) obj).h = null;
                return;
            case 13:
                ju8 ju8Var = (ju8) ((ct4) obj).c;
                ju8Var.d.p0(ju8Var.e, false);
                return;
            case 14:
                lt8 lt8Var = (lt8) obj;
                if (lt8Var.y) {
                    lt8Var.h("pollPosition();");
                }
                if (lt8Var.K) {
                    cn.h3(lt8Var.P, 500L);
                    return;
                }
                return;
            case 15:
                zh3 zh3Var = (zh3) obj;
                ArrayList arrayList = (ArrayList) zh3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    lv8 lv8Var = (lv8) arrayList.get(i5);
                    su4 su4Var = lv8Var.e;
                    if (su4Var != null && lv8Var.c == 1 && su4Var.i && !su4Var.O) {
                        if (!su4Var.d && su4Var.b.y() && Settings.canDrawOverlays(su4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != su4Var.h) {
                            su4Var.m();
                            su4Var.a();
                        }
                    }
                }
                zh3Var.d();
                return;
            case 16:
                ((iv8) obj).h0();
                return;
            case 17:
                lv8 lv8Var2 = (lv8) obj;
                if (lv8Var2.c == 1) {
                    lv8Var2.a.n0();
                    return;
                }
                return;
            case 18:
                ((yw8) obj).u--;
                return;
            case 19:
                ((qx8) obj).f();
                return;
            case 20:
                cn.I3(((yx8) obj).a);
                return;
            case 21:
                ((z19) ((w19) obj).c).z0();
                return;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new iq5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                return;
            case 23:
                h39 h39Var = (h39) obj;
                int size = 1073741823 - (1073741823 % h39Var.i3.size());
                di6 di6Var = h39Var.j3;
                h39Var.w3 = size;
                di6Var.g1(size, (h39Var.getMeasuredHeight() - h39Var.getChildAt(0).getMeasuredHeight()) >> 1);
                h39Var.H1(null, false);
                return;
            case 24:
                v59 v59Var = (v59) obj;
                pg6 pg6Var = v59Var.f;
                if (v59Var.b == 0) {
                    v59Var.c = true;
                    pg6Var.e(dg6.ON_PAUSE);
                }
                if (v59Var.a == 0 && v59Var.c) {
                    pg6Var.e(dg6.ON_STOP);
                    v59Var.d = true;
                    return;
                }
                return;
            case 25:
                RectF rectF = ProfileActivity.o7;
                ((e79) obj).a(0);
                return;
            case 26:
                f79 f79Var = (f79) obj;
                f79Var.Z0(f79Var.getTabProgress());
                return;
            case 27:
                i79 i79Var = (i79) obj;
                i79Var.G.getNotificationCenter().j(i79Var.F);
                return;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) ((wga) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    r79 r79Var = profileActivity.r0;
                    while (r79Var.H0.k(i2) != r79Var.getRealCount() - 1) {
                        i2++;
                    }
                    r79Var.x(i2, true);
                    return;
                }
                return;
            default:
                ProfileActivity profileActivity2 = ((k89) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().w5(profileActivity2.h1, 0, true, new it2(profileActivity2, true, (byte) 1));
                return;
        }
    }
}
