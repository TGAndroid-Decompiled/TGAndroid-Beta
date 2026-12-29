package defpackage;

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.LaunchActivity;
public final class nt0 implements Runnable {
    public final byte a;
    public final Object b;

    public nt0(Object obj, byte b) {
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
                ((mt0) obj).c();
                return;
            case 1:
                ((ot0) obj).a();
                return;
            case 2:
                ((pt0) obj).a();
                return;
            case 3:
                qu0 qu0Var = (qu0) obj;
                if (qu0Var.isAttachedToWindow() && !qu0Var.c.canScrollVertically(1)) {
                    qu0Var.a();
                    return;
                }
                return;
            case 4:
                ((ox3) obj).requestFocus();
                return;
            case 5:
                f21.u(((zw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 6:
                ((my0) obj).invalidate();
                return;
            case 7:
                ((cp) obj).e();
                return;
            case 8:
                dz0 dz0Var = (dz0) ((qo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = dz0Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dz0Var);
                }
                try {
                    dz0Var.C();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((wy0) obj).b.C();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 10:
                uz0 uz0Var = (uz0) obj;
                if (uz0Var.mo4d() != null) {
                    uz0Var.mo4d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 11:
                ((xz0) obj).f();
                return;
            case 12:
                y11 y11Var = (y11) obj;
                y11Var.d.C();
                y11Var.a.quitSafely();
                return;
            case 13:
                o41 o41Var = ((g31) obj).b;
                t31 t31Var = o41Var.e;
                t31Var.transitionRunningEnter = false;
                t31Var.onEnterTransitionEnd();
                if (o41Var.v) {
                    o41Var.i(true);
                    return;
                }
                return;
            case 14:
                nm.g(((eub) obj).link);
                v41.b0(LaunchActivity.R()).k(false).j();
                return;
            case 15:
                w71 w71Var = (w71) obj;
                w71Var.d.clear();
                w71Var.getMessagesController().n4.h(w71Var.e, w71Var.d);
                w71Var.h0();
                w71Var.finishFragment();
                return;
            case 16:
                ga2 ga2Var = (ga2) obj;
                ArrayList g1 = nm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(apa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(apa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    nm.h3(new vr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ga2Var));
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 17:
                ((j81) obj).dismiss();
                return;
            case 18:
                ((ab1) ((s8) obj).b).t0(true);
                return;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 20:
                cc1 cc1Var = (cc1) ((o1) obj).b;
                try {
                    CameraView cameraView = cc1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, cc1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = cc1Var.d;
                if (cameraView2 != null) {
                    cc1Var.p0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 21:
                tc1 tc1Var = (tc1) obj;
                if (tuh.e(512)) {
                    tc1Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((fd1) ((rj) obj).d).d0 = false;
                return;
            case 23:
                ((ed1) obj).invalidateSelf();
                return;
            case 24:
                Runnable runnable = ((wd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                xd1 xd1Var = (xd1) obj;
                xd1Var.j = null;
                xd1Var.i = null;
                ((Runnable) xd1Var.h).run();
                return;
            case 26:
                ng1 ng1Var = (ng1) obj;
                String str = ng1Var.r;
                if (str == null || str.length() > 0) {
                    ng1Var.n = true;
                    if (ng1Var.w.size() > 0) {
                        z = false;
                    }
                    ng1Var.l0(z);
                    ng1Var.n = false;
                    return;
                }
                return;
            case 27:
                dh1 dh1Var = (dh1) obj;
                if (dh1Var.W != -1) {
                    dh1Var.Y.getNotificationCenter().j(dh1Var.W);
                    dh1Var.W = -1;
                }
                if (z21.a) {
                    ug4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 28:
                kh1 kh1Var = ((jh1) obj).f;
                kh1Var.getNotificationCenter().j(kh1Var.O0);
                return;
            default:
                t10 t10Var = (t10) obj;
                Runnable runnable2 = (Runnable) t10Var.w;
                t10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
