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
public final class gs0 implements Runnable {
    public final byte a;
    public final Object b;

    public gs0(Object obj, byte b) {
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
                ((hs0) obj).a();
                return;
            case 1:
                lt0 lt0Var = (lt0) obj;
                if (lt0Var.isAttachedToWindow() && !lt0Var.c.canScrollVertically(1)) {
                    lt0Var.a();
                    return;
                }
                return;
            case 2:
                ((gv3) obj).requestFocus();
                return;
            case 3:
                y01.u(((uv0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 4:
                ((hx0) obj).invalidate();
                return;
            case 5:
                ((on) obj).e();
                return;
            case 6:
                yx0 yx0Var = (yx0) ((cn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = yx0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(yx0Var);
                }
                try {
                    yx0Var.F();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((rx0) obj).b.F();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 8:
                py0 py0Var = (py0) obj;
                if (py0Var.mo22d() != null) {
                    py0Var.mo22d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 9:
                ((sy0) obj).f();
                return;
            case 10:
                s01 s01Var = (s01) obj;
                s01Var.d.C();
                s01Var.a.quitSafely();
                return;
            case 11:
                h31 h31Var = ((y11) obj).b;
                l21 l21Var = h31Var.e;
                l21Var.transitionRunningEnter = false;
                l21Var.onEnterTransitionEnd();
                if (h31Var.v) {
                    h31Var.i(true);
                    return;
                }
                return;
            case 12:
                gl.g(((TL_account.TL_businessChatLink) obj).link);
                p31.b0(LaunchActivity.Q()).k(false).j();
                return;
            case 13:
                p61 p61Var = (p61) obj;
                p61Var.d.clear();
                p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
                p61Var.Y();
                p61Var.finishFragment();
                return;
            case 14:
                o92 o92Var = (o92) obj;
                ArrayList d1 = gl.d1();
                File file = (File) d1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(vja.e0)) {
                    int size = d1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) d1.get(i);
                        if (file2.getAbsolutePath().startsWith(vja.e0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    gl.d3(new kq0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), o92Var));
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            case 15:
                ((c71) obj).dismiss();
                return;
            case 16:
                ((w91) ((r8) obj).b).k0(true);
                return;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 18:
                za1 za1Var = (za1) ((p1) obj).b;
                try {
                    CameraView cameraView = za1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, za1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = za1Var.d;
                if (cameraView2 != null) {
                    za1Var.g0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 19:
                qb1 qb1Var = (qb1) obj;
                if (mb6.e(512)) {
                    qb1Var.invalidateSelf();
                    return;
                }
                return;
            case 20:
                ((yb1) obj).c.a0 = false;
                return;
            case 21:
                ((cc1) obj).invalidateSelf();
                return;
            case 22:
                Runnable runnable = ((tc1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                uc1 uc1Var = (uc1) obj;
                uc1Var.h = null;
                uc1Var.g = null;
                ((Runnable) uc1Var.f).run();
                return;
            case 24:
                we1 we1Var = (we1) obj;
                ve1 ve1Var = we1Var.a;
                if (ve1Var != null) {
                    ve1Var.requestFocus();
                    gl.F3(we1Var.a);
                    return;
                }
                return;
            case 25:
                jf1 jf1Var = (jf1) obj;
                String str = jf1Var.r;
                if (str == null || str.length() > 0) {
                    jf1Var.n = true;
                    if (jf1Var.w.size() > 0) {
                        z = false;
                    }
                    jf1Var.c0(z);
                    jf1Var.n = false;
                    return;
                }
                return;
            case 26:
                bg1 bg1Var = (bg1) obj;
                if (bg1Var.W != -1) {
                    bg1Var.Y.getNotificationCenter().j(bg1Var.W);
                    bg1Var.W = -1;
                }
                if (r11.a) {
                    ae4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 27:
                kg1 kg1Var = ((jg1) obj).f;
                kg1Var.getNotificationCenter().j(kg1Var.L0);
                return;
            case 28:
                g00 g00Var = (g00) obj;
                Runnable runnable2 = (Runnable) g00Var.w;
                g00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((et) obj).a(Boolean.FALSE);
                return;
        }
    }
}
