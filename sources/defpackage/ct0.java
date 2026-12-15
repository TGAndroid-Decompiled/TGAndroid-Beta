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
                ((vw3) obj).requestFocus();
                return;
            case 4:
                v11.u(((qw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 5:
                ((ey0) obj).invalidate();
                return;
            case 6:
                ((qo) obj).e();
                return;
            case 7:
                vy0 vy0Var = (vy0) ((eo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = vy0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vy0Var);
                }
                try {
                    vy0Var.E();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                try {
                    ((oy0) obj).b.E();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 9:
                mz0 mz0Var = (mz0) obj;
                if (mz0Var.mo22d() != null) {
                    mz0Var.mo22d().setDrawingFromOverlay(true);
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
                bm.g(((TL_account.TL_businessChatLink) obj).link);
                m41.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 14:
                p71 p71Var = (p71) obj;
                p71Var.d.clear();
                p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
                p71Var.a0();
                p71Var.finishFragment();
                return;
            case 15:
                la2 la2Var = (la2) obj;
                ArrayList f1 = bm.f1();
                File file = (File) f1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(doa.d0)) {
                    int size = f1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) f1.get(i);
                        if (file2.getAbsolutePath().startsWith(doa.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    bm.f3(new ir0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), la2Var));
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 16:
                ((c81) obj).dismiss();
                return;
            case 17:
                ((wa1) ((u8) obj).b).m0(true);
                return;
            case 18:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 19:
                zb1 zb1Var = (zb1) ((p1) obj).b;
                try {
                    CameraView cameraView = zb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, zb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = zb1Var.d;
                if (cameraView2 != null) {
                    zb1Var.i0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 20:
                qc1 qc1Var = (qc1) obj;
                if (we6.e(512)) {
                    qc1Var.invalidateSelf();
                    return;
                }
                return;
            case 21:
                ((yc1) obj).c.a0 = false;
                return;
            case 22:
                ((cd1) obj).invalidateSelf();
                return;
            case 23:
                Runnable runnable = ((td1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 24:
                ud1 ud1Var = (ud1) obj;
                ud1Var.h = null;
                ud1Var.g = null;
                ((Runnable) ud1Var.f).run();
                return;
            case 25:
                ig1 ig1Var = (ig1) obj;
                String str = ig1Var.r;
                if (str == null || str.length() > 0) {
                    ig1Var.n = true;
                    if (ig1Var.w.size() > 0) {
                        z = false;
                    }
                    ig1Var.e0(z);
                    ig1Var.n = false;
                    return;
                }
                return;
            case 26:
                ah1 ah1Var = (ah1) obj;
                if (ah1Var.W != -1) {
                    ah1Var.Y.getNotificationCenter().j(ah1Var.W);
                    ah1Var.W = -1;
                }
                if (o21.a) {
                    zf4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 27:
                ih1 ih1Var = ((hh1) obj).f;
                ih1Var.getNotificationCenter().j(ih1Var.L0);
                return;
            case 28:
                e10 e10Var = (e10) obj;
                Runnable runnable2 = (Runnable) e10Var.w;
                e10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((rd) obj).a(Boolean.FALSE);
                return;
        }
    }
}
