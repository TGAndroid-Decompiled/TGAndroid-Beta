package defpackage;

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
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
                fu0 fu0Var = (fu0) obj;
                if (fu0Var.isAttachedToWindow() && !fu0Var.c.canScrollVertically(1)) {
                    fu0Var.a();
                    return;
                }
                return;
            case 4:
                ((xv3) obj).requestFocus();
                return;
            case 5:
                j4h.u(((ow0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 6:
                ((by0) obj).invalidate();
                return;
            case 7:
                ((ep) obj).e();
                return;
            case 8:
                sy0 sy0Var = (sy0) ((so) obj).c;
                DialogInterface.OnDismissListener onDismissListener = sy0Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(sy0Var);
                }
                try {
                    sy0Var.C();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((ly0) obj).b.C();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 10:
                jz0 jz0Var = (jz0) obj;
                if (jz0Var.mo24d() != null) {
                    jz0Var.mo24d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 11:
                ((mz0) obj).f();
                return;
            case 12:
                n11 n11Var = (n11) obj;
                n11Var.d.C();
                n11Var.a.quitSafely();
                return;
            case 13:
                c41 c41Var = ((u21) obj).b;
                h31 h31Var = c41Var.e;
                h31Var.transitionRunningEnter = false;
                h31Var.onEnterTransitionEnd();
                if (c41Var.v) {
                    c41Var.i(true);
                    return;
                }
                return;
            case 14:
                pm.g(((lnb) obj).link);
                j41.b0(LaunchActivity.R()).k(false).j();
                return;
            case 15:
                k71 k71Var = (k71) obj;
                k71Var.d.clear();
                k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
                k71Var.e0();
                k71Var.finishFragment();
                return;
            case 16:
                z82 z82Var = (z82) obj;
                ArrayList g1 = pm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(oia.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(oia.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    pm.h3(new nr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), z82Var));
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 17:
                ((x71) obj).dismiss();
                return;
            case 18:
                ((la1) ((u8) obj).b).s0(true);
                return;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 20:
                nb1 nb1Var = (nb1) ((o1) obj).b;
                try {
                    CameraView cameraView = nb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, nb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.o0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 21:
                ec1 ec1Var = (ec1) obj;
                if (a3i.e(512)) {
                    ec1Var.invalidateSelf();
                    return;
                }
                return;
            case 22:
                ((qc1) ((tj) obj).d).d0 = false;
                return;
            case 23:
                ((pc1) obj).invalidateSelf();
                return;
            case 24:
                Runnable runnable = ((hd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                id1 id1Var = (id1) obj;
                id1Var.j = null;
                id1Var.i = null;
                ((Runnable) id1Var.h).run();
                return;
            case 26:
                yf1 yf1Var = (yf1) obj;
                String str = yf1Var.r;
                if (str == null || str.length() > 0) {
                    yf1Var.n = true;
                    if (yf1Var.w.size() > 0) {
                        z = false;
                    }
                    yf1Var.k0(z);
                    yf1Var.n = false;
                    return;
                }
                return;
            case 27:
                og1 og1Var = (og1) obj;
                if (og1Var.W != -1) {
                    og1Var.Y.getNotificationCenter().j(og1Var.W);
                    og1Var.W = -1;
                }
                if (n21.a) {
                    qe4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 28:
                vg1 vg1Var = ((ug1) obj).f;
                vg1Var.getNotificationCenter().j(vg1Var.O0);
                return;
            default:
                o10 o10Var = (o10) obj;
                Runnable runnable2 = (Runnable) o10Var.w;
                o10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
