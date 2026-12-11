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
public final class ct0 implements Runnable {
    public final byte a;
    public final Object b;

    public ct0(Object obj, byte b) {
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
                ((dt0) obj).a();
                return;
            case 1:
                ((et0) obj).a();
                return;
            case 2:
                iu0 iu0Var = (iu0) obj;
                if (iu0Var.isAttachedToWindow() && !iu0Var.c.canScrollVertically(1)) {
                    iu0Var.a();
                    return;
                }
                return;
            case 3:
                ((hw3) obj).requestFocus();
                return;
            case 4:
                v11.u(((qw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 5:
                ((ey0) obj).invalidate();
                return;
            case 6:
                ((po) obj).e();
                return;
            case 7:
                vy0 vy0Var = (vy0) ((co) obj).c;
                DialogInterface.OnDismissListener onDismissListener = vy0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vy0Var);
                }
                try {
                    vy0Var.E();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 8:
                try {
                    ((oy0) obj).b.E();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 9:
                mz0 mz0Var = (mz0) obj;
                if (mz0Var.mo21d() != null) {
                    mz0Var.mo21d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 10:
                ((pz0) obj).f();
                return;
            case 11:
                p11 p11Var = (p11) obj;
                p11Var.d.C();
                p11Var.a.quitSafely();
                return;
            case 12:
                e41 e41Var = ((v21) obj).b;
                i31 i31Var = e41Var.e;
                i31Var.transitionRunningEnter = false;
                i31Var.onEnterTransitionEnd();
                if (e41Var.v) {
                    e41Var.i(true);
                    return;
                }
                return;
            case 13:
                am.g(((TL_account.TL_businessChatLink) obj).link);
                m41.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 14:
                m71 m71Var = (m71) obj;
                m71Var.d.clear();
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                m71Var.a0();
                m71Var.finishFragment();
                return;
            case 15:
                ia2 ia2Var = (ia2) obj;
                ArrayList f1 = am.f1();
                File file = (File) f1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(uma.d0)) {
                    int size = f1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) f1.get(i);
                        if (file2.getAbsolutePath().startsWith(uma.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    am.f3(new ir0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ia2Var));
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 16:
                ((z71) obj).dismiss();
                return;
            case 17:
                ((ta1) ((t8) obj).b).m0(true);
                return;
            case 18:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 19:
                wb1 wb1Var = (wb1) ((p1) obj).b;
                try {
                    CameraView cameraView = wb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, wb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.i0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 20:
                nc1 nc1Var = (nc1) obj;
                if (ae6.e(512)) {
                    nc1Var.invalidateSelf();
                    return;
                }
                return;
            case 21:
                ((vc1) obj).c.a0 = false;
                return;
            case 22:
                ((zc1) obj).invalidateSelf();
                return;
            case 23:
                Runnable runnable = ((qd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 24:
                rd1 rd1Var = (rd1) obj;
                rd1Var.h = null;
                rd1Var.g = null;
                ((Runnable) rd1Var.f).run();
                return;
            case 25:
                eg1 eg1Var = (eg1) obj;
                String str = eg1Var.r;
                if (str == null || str.length() > 0) {
                    eg1Var.n = true;
                    if (eg1Var.w.size() > 0) {
                        z = false;
                    }
                    eg1Var.e0(z);
                    eg1Var.n = false;
                    return;
                }
                return;
            case 26:
                wg1 wg1Var = (wg1) obj;
                if (wg1Var.W != -1) {
                    wg1Var.Y.getNotificationCenter().j(wg1Var.W);
                    wg1Var.W = -1;
                }
                if (o21.a) {
                    lf4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 27:
                fh1 fh1Var = ((eh1) obj).f;
                fh1Var.getNotificationCenter().j(fh1Var.L0);
                return;
            case 28:
                d10 d10Var = (d10) obj;
                Runnable runnable2 = (Runnable) d10Var.w;
                d10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((qd) obj).a(Boolean.FALSE);
                return;
        }
    }
}
