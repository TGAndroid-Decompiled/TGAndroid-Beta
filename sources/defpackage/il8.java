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
public final class il8 implements Runnable {
    public final byte a;
    public final Object b;

    public il8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((v) ((e48) obj).b).r;
                photoViewer.r7.e();
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                }
                photoViewer.H1(true);
                return;
            case 1:
                PhotoViewer photoViewer2 = ((qk8) obj).b;
                Runnable runnable2 = photoViewer2.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer2.o4 = null;
                    return;
                }
                return;
            case 2:
                ((rl8) obj).y.e(true);
                return;
            case 3:
                ((vl8) obj).d = true;
                return;
            case 4:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = ft8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                if (!photoViewer3.s) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer3.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = ft8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer4 = zVar.a;
                if (!photoViewer4.s) {
                    i2 = bm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer4.P0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 5:
                ((hm8) obj).h = null;
                return;
            case 6:
                hm8 hm8Var = (hm8) ((yt4) obj).c;
                hm8Var.d.p0(hm8Var.e, false);
                return;
            case 7:
                jl8 jl8Var = (jl8) obj;
                if (jl8Var.y) {
                    jl8Var.h("pollPosition();");
                }
                if (jl8Var.H) {
                    bm.g3(jl8Var.M, 500L);
                    return;
                }
                return;
            case 8:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    jn8 jn8Var = (jn8) arrayList.get(i5);
                    up4 up4Var = jn8Var.e;
                    if (up4Var != null && jn8Var.c == 1 && up4Var.h && !up4Var.N) {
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
            case 9:
                ((gn8) obj).v1();
                return;
            case 10:
                jn8 jn8Var2 = (jn8) obj;
                if (jn8Var2.c == 1) {
                    jn8Var2.a.O1();
                    return;
                }
                return;
            case 11:
                ((uo8) obj).m--;
                return;
            case 12:
                ((mp8) obj).f();
                return;
            case 13:
                bm.H3(((up8) obj).a);
                return;
            case 14:
                jb9 jb9Var = ((lt8) obj).G;
                jb9Var.getAnimatedDrawable().J(0, true, false);
                jb9Var.d();
                return;
            case 15:
                ((ut8) ((rt8) obj).c).y0();
                return;
            case 16:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new jk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 17:
                cv8 cv8Var = (cv8) obj;
                int size = 1073741823 - (1073741823 % cv8Var.g3.size());
                qb6 qb6Var = cv8Var.h3;
                cv8Var.u3 = size;
                qb6Var.g1(size, (cv8Var.getMeasuredHeight() - cv8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                cv8Var.G1(null, false);
                return;
            case 18:
                ((olb) obj).r();
                return;
            case 19:
                ox8 ox8Var = (ox8) obj;
                ca6 ca6Var = ox8Var.f;
                if (ox8Var.b == 0) {
                    ox8Var.c = true;
                    ca6Var.e(q96.ON_PAUSE);
                }
                if (ox8Var.a == 0 && ox8Var.c) {
                    ca6Var.e(q96.ON_STOP);
                    ox8Var.d = true;
                    return;
                }
                return;
            case 20:
                RectF rectF = ProfileActivity.s7;
                ((ay8) obj).a(0);
                return;
            case 21:
                zy8 zy8Var = (zy8) obj;
                zy8Var.X0(zy8Var.getTabProgress());
                return;
            case 22:
                cz8 cz8Var = (cz8) obj;
                cz8Var.G.getNotificationCenter().j(cz8Var.F);
                return;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) ((p7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    lz8 lz8Var = profileActivity.o0;
                    while (lz8Var.E0.k(i2) != lz8Var.getRealCount() - 1) {
                        i2++;
                    }
                    lz8Var.x(i2, true);
                    return;
                }
                return;
            case 24:
                ProfileActivity profileActivity2 = ((i09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, (byte) 1));
                return;
            case 25:
                ((e19) obj).c();
                return;
            case 26:
                ((v19) obj).a();
                return;
            case 27:
                s19 s19Var = (s19) obj;
                s19Var.f.add(s19Var.c);
                s19Var.a();
                return;
            case 28:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            default:
                ((i49) obj).invalidate();
                return;
        }
    }
}
