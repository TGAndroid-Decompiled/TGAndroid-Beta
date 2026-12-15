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
public final class gl8 implements Runnable {
    public final byte a;
    public final Object b;

    public gl8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((nk8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 1:
                ((ol8) obj).y.e(true);
                return;
            case 2:
                ((sl8) obj).d = true;
                return;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = ct8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                int E2 = ct8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                ((em8) obj).h = null;
                return;
            case 5:
                em8 em8Var = (em8) ((xt4) obj).c;
                em8Var.d.p0(em8Var.e, false);
                return;
            case 6:
                fl8 fl8Var = (fl8) obj;
                if (fl8Var.y) {
                    fl8Var.h("pollPosition();");
                }
                if (fl8Var.H) {
                    bm.g3(fl8Var.M, 500L);
                    return;
                }
                return;
            case 7:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    gn8 gn8Var = (gn8) arrayList.get(i5);
                    tp4 tp4Var = gn8Var.e;
                    if (tp4Var != null && gn8Var.c == 1 && tp4Var.h && !tp4Var.N) {
                        if (!tp4Var.d && tp4Var.b.S() && Settings.canDrawOverlays(tp4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != tp4Var.g) {
                            tp4Var.m();
                            tp4Var.a();
                        }
                    }
                }
                bf3Var.d();
                return;
            case 8:
                ((dn8) obj).v1();
                return;
            case 9:
                gn8 gn8Var2 = (gn8) obj;
                if (gn8Var2.c == 1) {
                    gn8Var2.a.O1();
                    return;
                }
                return;
            case 10:
                ((ro8) obj).m--;
                return;
            case 11:
                ((jp8) obj).f();
                return;
            case 12:
                bm.H3(((rp8) obj).a);
                return;
            case 13:
                gb9 gb9Var = ((it8) obj).G;
                gb9Var.getAnimatedDrawable().J(0, true, false);
                gb9Var.d();
                return;
            case 14:
                ((rt8) ((ot8) obj).c).y0();
                return;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new gk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 16:
                zu8 zu8Var = (zu8) obj;
                int size = 1073741823 - (1073741823 % zu8Var.g3.size());
                nb6 nb6Var = zu8Var.h3;
                zu8Var.u3 = size;
                nb6Var.g1(size, (zu8Var.getMeasuredHeight() - zu8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                zu8Var.G1(null, false);
                return;
            case 17:
                ((jlb) obj).r();
                return;
            case 18:
                lx8 lx8Var = (lx8) obj;
                z96 z96Var = lx8Var.f;
                if (lx8Var.b == 0) {
                    lx8Var.c = true;
                    z96Var.e(n96.ON_PAUSE);
                }
                if (lx8Var.a == 0 && lx8Var.c) {
                    z96Var.e(n96.ON_STOP);
                    lx8Var.d = true;
                    return;
                }
                return;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((xx8) obj).a(0);
                return;
            case 20:
                wy8 wy8Var = (wy8) obj;
                wy8Var.X0(wy8Var.getTabProgress());
                return;
            case 21:
                zy8 zy8Var = (zy8) obj;
                zy8Var.G.getNotificationCenter().j(zy8Var.F);
                return;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((m7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    iz8 iz8Var = profileActivity.o0;
                    while (iz8Var.E0.k(i2) != iz8Var.getRealCount() - 1) {
                        i2++;
                    }
                    iz8Var.x(i2, true);
                    return;
                }
                return;
            case 23:
                ProfileActivity profileActivity2 = ((f09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, (byte) 1));
                return;
            case 24:
                ((b19) obj).c();
                return;
            case 25:
                ((s19) obj).a();
                return;
            case 26:
                p19 p19Var = (p19) obj;
                p19Var.f.add(p19Var.c);
                p19Var.a();
                return;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 28:
                ((f49) obj).invalidate();
                return;
            default:
                g49 g49Var = (g49) obj;
                if (g49Var.getParent() instanceof dg9) {
                    ((dg9) g49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(g49Var), g49Var);
                    return;
                } else {
                    g49Var.callOnClick();
                    return;
                }
        }
    }
}
