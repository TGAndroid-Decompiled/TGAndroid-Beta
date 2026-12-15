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
public final class hl8 implements Runnable {
    public final byte a;
    public final Object b;

    public hl8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((ok8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 1:
                ((pl8) obj).y.e(true);
                return;
            case 2:
                ((tl8) obj).d = true;
                return;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = dt8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                int E2 = dt8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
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
                ((fm8) obj).h = null;
                return;
            case 5:
                fm8 fm8Var = (fm8) ((yt4) obj).c;
                fm8Var.d.p0(fm8Var.e, false);
                return;
            case 6:
                gl8 gl8Var = (gl8) obj;
                if (gl8Var.y) {
                    gl8Var.h("pollPosition();");
                }
                if (gl8Var.H) {
                    bm.g3(gl8Var.M, 500L);
                    return;
                }
                return;
            case 7:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    hn8 hn8Var = (hn8) arrayList.get(i5);
                    up4 up4Var = hn8Var.e;
                    if (up4Var != null && hn8Var.c == 1 && up4Var.h && !up4Var.N) {
                        if (!up4Var.d && up4Var.b.S() && Settings.canDrawOverlays(up4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != up4Var.g) {
                            up4Var.m();
                            up4Var.a();
                        }
                    }
                }
                bf3Var.d();
                return;
            case 8:
                ((en8) obj).v1();
                return;
            case 9:
                hn8 hn8Var2 = (hn8) obj;
                if (hn8Var2.c == 1) {
                    hn8Var2.a.O1();
                    return;
                }
                return;
            case 10:
                ((so8) obj).m--;
                return;
            case 11:
                ((kp8) obj).f();
                return;
            case 12:
                bm.H3(((sp8) obj).a);
                return;
            case 13:
                hb9 hb9Var = ((jt8) obj).G;
                hb9Var.getAnimatedDrawable().J(0, true, false);
                hb9Var.d();
                return;
            case 14:
                ((st8) ((pt8) obj).c).y0();
                return;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new hk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 16:
                av8 av8Var = (av8) obj;
                int size = 1073741823 - (1073741823 % av8Var.g3.size());
                ob6 ob6Var = av8Var.h3;
                av8Var.u3 = size;
                ob6Var.g1(size, (av8Var.getMeasuredHeight() - av8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                av8Var.G1(null, false);
                return;
            case 17:
                ((mlb) obj).r();
                return;
            case 18:
                mx8 mx8Var = (mx8) obj;
                aa6 aa6Var = mx8Var.f;
                if (mx8Var.b == 0) {
                    mx8Var.c = true;
                    aa6Var.e(o96.ON_PAUSE);
                }
                if (mx8Var.a == 0 && mx8Var.c) {
                    aa6Var.e(o96.ON_STOP);
                    mx8Var.d = true;
                    return;
                }
                return;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((yx8) obj).a(0);
                return;
            case 20:
                xy8 xy8Var = (xy8) obj;
                xy8Var.X0(xy8Var.getTabProgress());
                return;
            case 21:
                az8 az8Var = (az8) obj;
                az8Var.G.getNotificationCenter().j(az8Var.F);
                return;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((n7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    jz8 jz8Var = profileActivity.o0;
                    while (jz8Var.E0.k(i2) != jz8Var.getRealCount() - 1) {
                        i2++;
                    }
                    jz8Var.x(i2, true);
                    return;
                }
                return;
            case 23:
                ProfileActivity profileActivity2 = ((g09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, (byte) 1));
                return;
            case 24:
                ((c19) obj).c();
                return;
            case 25:
                ((t19) obj).a();
                return;
            case 26:
                q19 q19Var = (q19) obj;
                q19Var.f.add(q19Var.c);
                q19Var.a();
                return;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 28:
                ((g49) obj).invalidate();
                return;
            default:
                h49 h49Var = (h49) obj;
                if (h49Var.getParent() instanceof eg9) {
                    ((eg9) h49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(h49Var), h49Var);
                    return;
                } else {
                    h49Var.callOnClick();
                    return;
                }
        }
    }
}
