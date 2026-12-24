package defpackage;

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
public final class qu0 implements Runnable {
    public final byte a;
    public final Object b;

    public qu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pu0) obj).c();
                return;
            case 1:
                ((ru0) obj).a();
                return;
            case 2:
                ((su0) obj).a();
                return;
            case 3:
                vv0 vv0Var = (vv0) obj;
                if (vv0Var.isAttachedToWindow() && !vv0Var.c.canScrollVertically(1)) {
                    vv0Var.a();
                    return;
                }
                return;
            case 4:
                ((t04) obj).requestFocus();
                return;
            case 5:
                m31.u(((dy0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 6:
                ((rz0) obj).invalidate();
                return;
            case 7:
                ((rp) obj).e();
                return;
            case 8:
                i01 i01Var = (i01) ((fp) obj).c;
                DialogInterface.OnDismissListener onDismissListener = i01Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(i01Var);
                }
                try {
                    i01Var.D();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((b01) obj).b.D();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 10:
                a11 a11Var = (a11) obj;
                if (a11Var.mo23d() != null) {
                    a11Var.mo23d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 11:
                ((d11) obj).f();
                return;
            case 12:
                f31 f31Var = (f31) obj;
                f31Var.d.C();
                f31Var.a.quitSafely();
                return;
            case 13:
                w51 w51Var = ((n41) obj).b;
                a51 a51Var = w51Var.e;
                a51Var.transitionRunningEnter = false;
                a51Var.onEnterTransitionEnd();
                if (w51Var.v) {
                    w51Var.i(true);
                    return;
                }
                return;
            case 14:
                cn.g(((TL_account.TL_businessChatLink) obj).link);
                d61.b0(LaunchActivity.R()).k(false).j();
                return;
            case 15:
                g91 g91Var = (g91) obj;
                g91Var.d.clear();
                g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
                g91Var.g0();
                g91Var.finishFragment();
                return;
            case 16:
                pc2 pc2Var = (pc2) obj;
                ArrayList g1 = cn.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(yxa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(yxa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    cn.g3(new ys0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), pc2Var));
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 17:
                ((t91) obj).dismiss();
                return;
            case 18:
                ((mc1) ((u8) obj).b).s0(true);
                return;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 20:
                pd1 pd1Var = (pd1) ((o1) obj).b;
                try {
                    CameraView cameraView = pd1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, pd1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = pd1Var.d;
                if (cameraView2 != null) {
                    pd1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 21:
                ge1 ge1Var = (ge1) obj;
                if (ol6.e(512)) {
                    ge1Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((oe1) obj).c.d0 = false;
                return;
            case 23:
                ((se1) obj).invalidateSelf();
                return;
            case 24:
                Runnable runnable = ((kf1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                lf1 lf1Var = (lf1) obj;
                lf1Var.h = null;
                lf1Var.g = null;
                ((Runnable) lf1Var.f).run();
                return;
            case 26:
                ai1 ai1Var = (ai1) obj;
                String str = ai1Var.r;
                if (str == null || str.length() > 0) {
                    ai1Var.n = true;
                    if (ai1Var.w.size() > 0) {
                        z = false;
                    }
                    ai1Var.k0(z);
                    ai1Var.n = false;
                    return;
                }
                return;
            case 27:
                si1 si1Var = (si1) obj;
                if (si1Var.W != -1) {
                    si1Var.Y.getNotificationCenter().j(si1Var.W);
                    si1Var.W = -1;
                }
                if (g41.a) {
                    tk4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 28:
                aj1 aj1Var = ((zi1) obj).f;
                aj1Var.getNotificationCenter().j(aj1Var.O0);
                return;
            default:
                k20 k20Var = (k20) obj;
                Runnable runnable2 = (Runnable) k20Var.w;
                k20Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
