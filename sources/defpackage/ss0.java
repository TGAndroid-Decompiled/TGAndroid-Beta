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
public final class ss0 implements Runnable {
    public final byte a;
    public final Object b;

    public ss0(Object obj, byte b) {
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
                ((ts0) obj).a();
                return;
            case 1:
                xt0 xt0Var = (xt0) obj;
                if (xt0Var.isAttachedToWindow() && !xt0Var.c.canScrollVertically(1)) {
                    xt0Var.a();
                    return;
                }
                return;
            case 2:
                ((zv3) obj).requestFocus();
                return;
            case 3:
                k11.u(((gw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 4:
                ((tx0) obj).invalidate();
                return;
            case 5:
                ((bo) obj).e();
                return;
            case 6:
                ky0 ky0Var = (ky0) ((pn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = ky0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ky0Var);
                }
                try {
                    ky0Var.E();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((dy0) obj).b.E();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 8:
                bz0 bz0Var = (bz0) obj;
                if (bz0Var.mo9d() != null) {
                    bz0Var.mo9d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 9:
                ((ez0) obj).f();
                return;
            case 10:
                e11 e11Var = (e11) obj;
                e11Var.d.C();
                e11Var.a.quitSafely();
                return;
            case 11:
                t31 t31Var = ((k21) obj).b;
                x21 x21Var = t31Var.e;
                x21Var.transitionRunningEnter = false;
                x21Var.onEnterTransitionEnd();
                if (t31Var.v) {
                    t31Var.i(true);
                    return;
                }
                return;
            case 12:
                ol.g(((TL_account.TL_businessChatLink) obj).link);
                b41.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 13:
                b71 b71Var = (b71) obj;
                b71Var.d.clear();
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                b71Var.Z();
                b71Var.finishFragment();
                return;
            case 14:
                ba2 ba2Var = (ba2) obj;
                ArrayList d1 = ol.d1();
                File file = (File) d1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(lka.d0)) {
                    int size = d1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) d1.get(i);
                        if (file2.getAbsolutePath().startsWith(lka.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    ol.d3(new wq0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ba2Var));
                    return;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
            case 15:
                ((o71) obj).dismiss();
                return;
            case 16:
                ((ia1) ((r8) obj).b).l0(true);
                return;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 18:
                lb1 lb1Var = (lb1) ((p1) obj).b;
                try {
                    CameraView cameraView = lb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, lb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = lb1Var.d;
                if (cameraView2 != null) {
                    lb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 19:
                cc1 cc1Var = (cc1) obj;
                if (fc6.e(512)) {
                    cc1Var.invalidateSelf();
                    return;
                }
                return;
            case 20:
                ((kc1) obj).c.a0 = false;
                return;
            case 21:
                ((oc1) obj).invalidateSelf();
                return;
            case 22:
                Runnable runnable = ((fd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                gd1 gd1Var = (gd1) obj;
                gd1Var.h = null;
                gd1Var.g = null;
                ((Runnable) gd1Var.f).run();
                return;
            case 24:
                jf1 jf1Var = (jf1) obj;
                if1 if1Var = jf1Var.a;
                if (if1Var != null) {
                    if1Var.requestFocus();
                    ol.F3(jf1Var.a);
                    return;
                }
                return;
            case 25:
                wf1 wf1Var = (wf1) obj;
                String str = wf1Var.r;
                if (str == null || str.length() > 0) {
                    wf1Var.n = true;
                    if (wf1Var.w.size() > 0) {
                        z = false;
                    }
                    wf1Var.d0(z);
                    wf1Var.n = false;
                    return;
                }
                return;
            case 26:
                og1 og1Var = (og1) obj;
                if (og1Var.W != -1) {
                    og1Var.Y.getNotificationCenter().j(og1Var.W);
                    og1Var.W = -1;
                }
                if (d21.a) {
                    ue4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 27:
                xg1 xg1Var = ((wg1) obj).f;
                xg1Var.getNotificationCenter().j(xg1Var.L0);
                return;
            case 28:
                t00 t00Var = (t00) obj;
                Runnable runnable2 = (Runnable) t00Var.w;
                t00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((st) obj).a(Boolean.FALSE);
                return;
        }
    }
}
