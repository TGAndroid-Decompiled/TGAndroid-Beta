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
                ((bt0) obj).c();
                return;
            case 1:
                ((dt0) obj).a();
                return;
            case 2:
                ((et0) obj).a();
                return;
            case 3:
                iu0 iu0Var = (iu0) obj;
                if (iu0Var.isAttachedToWindow() && !iu0Var.c.canScrollVertically(1)) {
                    iu0Var.a();
                    return;
                }
                return;
            case 4:
                ((jw3) obj).requestFocus();
                return;
            case 5:
                v11.u(((rw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 6:
                ((ey0) obj).invalidate();
                return;
            case 7:
                ((po) obj).e();
                return;
            case 8:
                vy0 vy0Var = (vy0) ((co) obj).c;
                DialogInterface.OnDismissListener onDismissListener = vy0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vy0Var);
                }
                try {
                    vy0Var.F();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((oy0) obj).b.F();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 10:
                mz0 mz0Var = (mz0) obj;
                if (mz0Var.mo22d() != null) {
                    mz0Var.mo22d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 11:
                ((pz0) obj).f();
                return;
            case 12:
                p11 p11Var = (p11) obj;
                p11Var.d.C();
                p11Var.a.quitSafely();
                return;
            case 13:
                e41 e41Var = ((v21) obj).b;
                i31 i31Var = e41Var.e;
                i31Var.transitionRunningEnter = false;
                i31Var.onEnterTransitionEnd();
                if (e41Var.v) {
                    e41Var.i(true);
                    return;
                }
                return;
            case 14:
                bm.g(((TL_account.TL_businessChatLink) obj).link);
                m41.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 15:
                m71 m71Var = (m71) obj;
                m71Var.d.clear();
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                m71Var.Z();
                m71Var.finishFragment();
                return;
            case 16:
                ka2 ka2Var = (ka2) obj;
                ArrayList f1 = bm.f1();
                File file = (File) f1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(bna.d0)) {
                    int size = f1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) f1.get(i);
                        if (file2.getAbsolutePath().startsWith(bna.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    bm.f3(new hr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ka2Var));
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 17:
                ((z71) obj).dismiss();
                return;
            case 18:
                ((ta1) ((t8) obj).b).l0(true);
                return;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 20:
                wb1 wb1Var = (wb1) ((p1) obj).b;
                try {
                    CameraView cameraView = wb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, wb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 21:
                nc1 nc1Var = (nc1) obj;
                if (be6.e(512)) {
                    nc1Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((vc1) obj).c.a0 = false;
                return;
            case 23:
                ((zc1) obj).invalidateSelf();
                return;
            case 24:
                Runnable runnable = ((qd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                rd1 rd1Var = (rd1) obj;
                rd1Var.h = null;
                rd1Var.g = null;
                ((Runnable) rd1Var.f).run();
                return;
            case 26:
                tf1 tf1Var = (tf1) obj;
                sf1 sf1Var = tf1Var.a;
                if (sf1Var != null) {
                    sf1Var.requestFocus();
                    bm.H3(tf1Var.a);
                    return;
                }
                return;
            case 27:
                gg1 gg1Var = (gg1) obj;
                String str = gg1Var.r;
                if (str == null || str.length() > 0) {
                    gg1Var.n = true;
                    if (gg1Var.w.size() > 0) {
                        z = false;
                    }
                    gg1Var.d0(z);
                    gg1Var.n = false;
                    return;
                }
                return;
            case 28:
                yg1 yg1Var = (yg1) obj;
                if (yg1Var.W != -1) {
                    yg1Var.Y.getNotificationCenter().j(yg1Var.W);
                    yg1Var.W = -1;
                }
                if (o21.a) {
                    mf4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                hh1 hh1Var = ((gh1) obj).f;
                hh1Var.getNotificationCenter().j(hh1Var.L0);
                return;
        }
    }
}
