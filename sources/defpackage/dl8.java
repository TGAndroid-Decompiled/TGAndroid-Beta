package defpackage;

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.z;
public final class dl8 implements Runnable {
    public final byte a;
    public final Object b;

    public dl8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((kk8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 1:
                ((ll8) obj).y.e(true);
                return;
            case 2:
                ((pl8) obj).d = true;
                return;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = zs8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                if (!photoViewer2.s) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer2.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = zs8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                if (!photoViewer3.s) {
                    i2 = bm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer3.P0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 4:
                ((bm8) obj).h = null;
                return;
            case 5:
                bm8 bm8Var = (bm8) ((vt4) obj).c;
                bm8Var.d.p0(bm8Var.e, false);
                return;
            case 6:
                cl8 cl8Var = (cl8) obj;
                if (cl8Var.y) {
                    cl8Var.h("pollPosition();");
                }
                if (cl8Var.H) {
                    bm.g3(cl8Var.M, 500L);
                    return;
                }
                return;
            case 7:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    dn8 dn8Var = (dn8) arrayList.get(i5);
                    rp4 rp4Var = dn8Var.e;
                    if (rp4Var != null && dn8Var.c == 1 && rp4Var.h && !rp4Var.N) {
                        if (!rp4Var.d && rp4Var.b.S() && Settings.canDrawOverlays(rp4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != rp4Var.g) {
                            rp4Var.m();
                            rp4Var.a();
                        }
                    }
                }
                bf3Var.d();
                return;
            case 8:
                ((an8) obj).v1();
                return;
            case 9:
                dn8 dn8Var2 = (dn8) obj;
                if (dn8Var2.c == 1) {
                    dn8Var2.a.O1();
                    return;
                }
                return;
            case 10:
                ((oo8) obj).m--;
                return;
            case 11:
                ((gp8) obj).f();
                return;
            case 12:
                bm.H3(((op8) obj).a);
                return;
            case 13:
                db9 db9Var = ((ft8) obj).G;
                db9Var.getAnimatedDrawable().J(0, true, false);
                db9Var.d();
                return;
            case 14:
                ((ot8) ((lt8) obj).c).y0();
                return;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new ek5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 16:
                wu8 wu8Var = (wu8) obj;
                int size = 1073741823 - (1073741823 % wu8Var.g3.size());
                lb6 lb6Var = wu8Var.h3;
                wu8Var.u3 = size;
                lb6Var.g1(size, (wu8Var.getMeasuredHeight() - wu8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                wu8Var.G1(null, false);
                return;
            case 17:
                ((clb) obj).r();
                return;
            case 18:
                ix8 ix8Var = (ix8) obj;
                x96 x96Var = ix8Var.f;
                if (ix8Var.b == 0) {
                    ix8Var.c = true;
                    x96Var.e(l96.ON_PAUSE);
                }
                if (ix8Var.a == 0 && ix8Var.c) {
                    x96Var.e(l96.ON_STOP);
                    ix8Var.d = true;
                    return;
                }
                return;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((ux8) obj).a(0);
                return;
            case 20:
                sy8 sy8Var = (sy8) obj;
                sy8Var.X0(sy8Var.getTabProgress());
                return;
            case 21:
                vy8 vy8Var = (vy8) obj;
                vy8Var.G.getNotificationCenter().j(vy8Var.F);
                return;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((j7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    ez8 ez8Var = profileActivity.o0;
                    while (ez8Var.E0.k(i2) != ez8Var.getRealCount() - 1) {
                        i2++;
                    }
                    ez8Var.x(i2, true);
                    return;
                }
                return;
            case 23:
                ProfileActivity profileActivity2 = ((a09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, (byte) 1));
                return;
            case 24:
                ((y09) obj).c();
                return;
            case 25:
                ((p19) obj).a();
                return;
            case 26:
                m19 m19Var = (m19) obj;
                m19Var.f.add(m19Var.c);
                m19Var.a();
                return;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 28:
                ((c49) obj).invalidate();
                return;
            default:
                d49 d49Var = (d49) obj;
                if (d49Var.getParent() instanceof ag9) {
                    ((ag9) d49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(d49Var), d49Var);
                    return;
                } else {
                    d49Var.callOnClick();
                    return;
                }
        }
    }
}
