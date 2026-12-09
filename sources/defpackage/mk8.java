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
public final class mk8 implements Runnable {
    public final byte a;
    public final Object b;

    public mk8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((tj8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 1:
                ((uk8) obj).y.e(true);
                return;
            case 2:
                ((yk8) obj).d = true;
                return;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = js8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                int E2 = js8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                ((kl8) obj).h = null;
                return;
            case 5:
                kl8 kl8Var = (kl8) ((kt4) obj).c;
                kl8Var.d.p0(kl8Var.e, false);
                return;
            case 6:
                lk8 lk8Var = (lk8) obj;
                if (lk8Var.y) {
                    lk8Var.h("pollPosition();");
                }
                if (lk8Var.H) {
                    bm.g3(lk8Var.M, 500L);
                    return;
                }
                return;
            case 7:
                pe3 pe3Var = (pe3) obj;
                ArrayList arrayList = (ArrayList) pe3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    nm8 nm8Var = (nm8) arrayList.get(i5);
                    gp4 gp4Var = nm8Var.e;
                    if (gp4Var != null && nm8Var.c == 1 && gp4Var.h && !gp4Var.N) {
                        if (!gp4Var.d && gp4Var.b.I() && Settings.canDrawOverlays(gp4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != gp4Var.g) {
                            gp4Var.m();
                            gp4Var.a();
                        }
                    }
                }
                pe3Var.d();
                return;
            case 8:
                ((km8) obj).m0();
                return;
            case 9:
                nm8 nm8Var2 = (nm8) obj;
                if (nm8Var2.c == 1) {
                    nm8Var2.a.v0();
                    return;
                }
                return;
            case 10:
                ((yn8) obj).m--;
                return;
            case 11:
                ((qo8) obj).f();
                return;
            case 12:
                bm.H3(((yo8) obj).a);
                return;
            case 13:
                la9 la9Var = ((ps8) obj).G;
                la9Var.getAnimatedDrawable().J(0, true, false);
                la9Var.d();
                return;
            case 14:
                ((ys8) ((vs8) obj).c).y0();
                return;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new kj5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 16:
                gu8 gu8Var = (gu8) obj;
                int size = 1073741823 - (1073741823 % gu8Var.g3.size());
                ra6 ra6Var = gu8Var.h3;
                gu8Var.u3 = size;
                ra6Var.g1(size, (gu8Var.getMeasuredHeight() - gu8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                gu8Var.G1(null, false);
                return;
            case 17:
                ((vjb) obj).r();
                return;
            case 18:
                rw8 rw8Var = (rw8) obj;
                d96 d96Var = rw8Var.f;
                if (rw8Var.b == 0) {
                    rw8Var.c = true;
                    d96Var.e(r86.ON_PAUSE);
                }
                if (rw8Var.a == 0 && rw8Var.c) {
                    d96Var.e(r86.ON_STOP);
                    rw8Var.d = true;
                    return;
                }
                return;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((dx8) obj).a(0);
                return;
            case 20:
                by8 by8Var = (by8) obj;
                by8Var.X0(by8Var.getTabProgress());
                return;
            case 21:
                ey8 ey8Var = (ey8) obj;
                ey8Var.G.getNotificationCenter().j(ey8Var.F);
                return;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((pu) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    ny8 ny8Var = profileActivity.o0;
                    while (ny8Var.E0.k(i2) != ny8Var.getRealCount() - 1) {
                        i2++;
                    }
                    ny8Var.x(i2, true);
                    return;
                }
                return;
            case 23:
                ProfileActivity profileActivity2 = ((iz8) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new oq2(profileActivity2, true, (byte) 1));
                return;
            case 24:
                ((g09) obj).c();
                return;
            case 25:
                ((x09) obj).a();
                return;
            case 26:
                u09 u09Var = (u09) obj;
                u09Var.f.add(u09Var.c);
                u09Var.a();
                return;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 28:
                ((l39) obj).invalidate();
                return;
            default:
                m39 m39Var = (m39) obj;
                if (m39Var.getParent() instanceof hf9) {
                    ((hf9) m39Var.getParent()).getOnItemClickListener().d(RecyclerView.S(m39Var), m39Var);
                    return;
                } else {
                    m39Var.callOnClick();
                    return;
                }
        }
    }
}
