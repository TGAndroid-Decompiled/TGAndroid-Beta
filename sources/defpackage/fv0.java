package defpackage;

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class fv0 implements Runnable {
    public final byte a;
    public final Object b;

    public fv0(Object obj, byte b) {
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
                ((hu3) obj).requestFocus();
                return;
            case 1:
                n01.u(((jv0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                ((ww0) obj).invalidate();
                return;
            case 3:
                ((on) obj).e();
                return;
            case 4:
                nx0 nx0Var = (nx0) ((cn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = nx0Var.I0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(nx0Var);
                }
                try {
                    nx0Var.H();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 5:
                try {
                    ((gx0) obj).b.H();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 6:
                ey0 ey0Var = (ey0) obj;
                if (ey0Var.mo23d() != null) {
                    ey0Var.mo23d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 7:
                ((hy0) obj).f();
                return;
            case 8:
                h01 h01Var = (h01) obj;
                h01Var.d.C();
                h01Var.a.quitSafely();
                return;
            case 9:
                w21 w21Var = ((n11) obj).b;
                a21 a21Var = w21Var.e;
                a21Var.transitionRunningEnter = false;
                a21Var.onEnterTransitionEnd();
                if (w21Var.v) {
                    w21Var.i(true);
                    return;
                }
                return;
            case 10:
                gl.g(((TL_account.TL_businessChatLink) obj).link);
                e31.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 11:
                e61 e61Var = (e61) obj;
                e61Var.d.clear();
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                e61Var.X();
                e61Var.finishFragment();
                return;
            case 12:
                t82 t82Var = (t82) obj;
                ArrayList d1 = gl.d1();
                File file = (File) d1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(kha.e0)) {
                    int size = d1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) d1.get(i);
                        if (file2.getAbsolutePath().startsWith(kha.e0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    gl.d3(new zp0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), t82Var));
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            case 13:
                ((r61) obj).dismiss();
                return;
            case 14:
                ((k91) ((r8) obj).b).j0(true);
                return;
            case 15:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 16:
                na1 na1Var = (na1) ((p1) obj).b;
                try {
                    CameraView cameraView = na1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, na1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = na1Var.d;
                if (cameraView2 != null) {
                    na1Var.f0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 17:
                eb1 eb1Var = (eb1) obj;
                if (l96.e(512)) {
                    eb1Var.invalidateSelf();
                    return;
                }
                return;
            case 18:
                ((nb1) obj).c.a0 = false;
                return;
            case 19:
                ((rb1) obj).invalidateSelf();
                return;
            case 20:
                Runnable runnable = ((ic1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 21:
                ce4 ce4Var = (ce4) obj;
                ce4Var.g = null;
                ce4Var.f = null;
                ((Runnable) ce4Var.e).run();
                return;
            case 22:
                ke1 ke1Var = (ke1) obj;
                je1 je1Var = ke1Var.a;
                if (je1Var != null) {
                    je1Var.requestFocus();
                    gl.F3(ke1Var.a);
                    return;
                }
                return;
            case 23:
                xe1 xe1Var = (xe1) obj;
                String str = xe1Var.r;
                if (str == null || str.length() > 0) {
                    xe1Var.n = true;
                    if (xe1Var.w.size() > 0) {
                        z = false;
                    }
                    xe1Var.b0(z);
                    xe1Var.n = false;
                    return;
                }
                return;
            case 24:
                pf1 pf1Var = (pf1) obj;
                if (pf1Var.W != -1) {
                    pf1Var.Y.getNotificationCenter().j(pf1Var.W);
                    pf1Var.W = -1;
                }
                if (g11.a) {
                    yc4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 25:
                yf1 yf1Var = ((xf1) obj).f;
                yf1Var.getNotificationCenter().j(yf1Var.L0);
                return;
            case 26:
                uz uzVar = (uz) obj;
                Runnable runnable2 = (Runnable) uzVar.w;
                uzVar.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 27:
                ((ft) obj).a(Boolean.FALSE);
                return;
            case 28:
                ((a) obj).invalidate();
                return;
            default:
                ((a8) obj).performClick();
                return;
        }
    }
}
