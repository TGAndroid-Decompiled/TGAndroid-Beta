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
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.b0;
import org.telegram.ui.z;
public final class ok8 implements Runnable {
    public final byte a;
    public final Object b;

    public ok8(Object obj, byte b) {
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
                ((pk8) obj).d = true;
                return;
            case 1:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = zr8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer = zVar.a;
                if (!photoViewer.s) {
                    i = am.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = zr8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                if (!photoViewer2.s) {
                    i2 = am.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer2.P0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 2:
                ((bl8) obj).h = null;
                return;
            case 3:
                bl8 bl8Var = (bl8) ((it4) obj).c;
                bl8Var.d.p0(bl8Var.e, false);
                return;
            case 4:
                ck8 ck8Var = (ck8) obj;
                if (ck8Var.y) {
                    ck8Var.h("pollPosition();");
                }
                if (ck8Var.H) {
                    am.g3(ck8Var.M, 500L);
                    return;
                }
                return;
            case 5:
                ne3 ne3Var = (ne3) obj;
                ArrayList arrayList = (ArrayList) ne3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    dm8 dm8Var = (dm8) arrayList.get(i5);
                    ep4 ep4Var = dm8Var.e;
                    if (ep4Var != null && dm8Var.c == 1 && ep4Var.h && !ep4Var.N) {
                        if (!ep4Var.d && ep4Var.b.G() && Settings.canDrawOverlays(ep4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != ep4Var.g) {
                            ep4Var.m();
                            ep4Var.a();
                        }
                    }
                }
                ne3Var.d();
                return;
            case 6:
                ((am8) obj).l0();
                return;
            case 7:
                dm8 dm8Var2 = (dm8) obj;
                if (dm8Var2.c == 1) {
                    dm8Var2.a.t0();
                    return;
                }
                return;
            case 8:
                ((on8) obj).m--;
                return;
            case 9:
                ((go8) obj).f();
                return;
            case 10:
                am.H3(((oo8) obj).a);
                return;
            case 11:
                ca9 ca9Var = ((fs8) obj).G;
                ca9Var.getAnimatedDrawable().J(0, true, false);
                ca9Var.d();
                return;
            case 12:
                ((os8) ((ls8) obj).c).y0();
                return;
            case 13:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new jj5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 14:
                wt8 wt8Var = (wt8) obj;
                int size = 1073741823 - (1073741823 % wt8Var.g3.size());
                pa6 pa6Var = wt8Var.h3;
                wt8Var.u3 = size;
                pa6Var.g1(size, (wt8Var.getMeasuredHeight() - wt8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                wt8Var.G1(null, false);
                return;
            case 15:
                ((qjb) obj).r();
                return;
            case 16:
                iw8 iw8Var = (iw8) obj;
                b96 b96Var = iw8Var.f;
                if (iw8Var.b == 0) {
                    iw8Var.c = true;
                    b96Var.e(p86.ON_PAUSE);
                }
                if (iw8Var.a == 0 && iw8Var.c) {
                    b96Var.e(p86.ON_STOP);
                    iw8Var.d = true;
                    return;
                }
                return;
            case 17:
                RectF rectF = ProfileActivity.s7;
                ((uw8) obj).a(0);
                return;
            case 18:
                sx8 sx8Var = (sx8) obj;
                sx8Var.X0(sx8Var.getTabProgress());
                return;
            case 19:
                vx8 vx8Var = (vx8) obj;
                vx8Var.G.getNotificationCenter().j(vx8Var.F);
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) ((f6a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    ey8 ey8Var = profileActivity.o0;
                    while (ey8Var.E0.k(i2) != ey8Var.getRealCount() - 1) {
                        i2++;
                    }
                    ey8Var.x(i2, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity2 = ((zy8) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new nq2(profileActivity2, true, (byte) 1));
                return;
            case 22:
                ((wz8) obj).c();
                return;
            case 23:
                ((n09) obj).a();
                return;
            case 24:
                k09 k09Var = (k09) obj;
                k09Var.f.add(k09Var.c);
                k09Var.a();
                return;
            case 25:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 26:
                ((a39) obj).invalidate();
                return;
            case 27:
                b39 b39Var = (b39) obj;
                if (b39Var.getParent() instanceof ye9) {
                    ((ye9) b39Var.getParent()).getOnItemClickListener().d(RecyclerView.S(b39Var), b39Var);
                    return;
                } else {
                    b39Var.callOnClick();
                    return;
                }
            case 28:
                ((beb) obj).f();
                return;
            default:
                int i6 = ProfileStoriesView.t0;
                am.Z3((ProfileStoriesView) obj);
                return;
        }
    }
}
