package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bv9 implements Runnable {
    public final byte a;
    public final uv9 b;

    public bv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = uv9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !zv9.e()) {
                    zv9.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = uv9Var.x;
                if (!uv9Var.u0 && !uv9Var.J0) {
                    if (ae2.w(14, uv9Var.d)) {
                        textView.setText(gl.T2(ue6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = uv9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(ue6.a0(null, null, 2131747885, str));
                    }
                    uv9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    vo8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!uv9Var.J0) {
                    gl.e3(uv9Var.N0, 2000L);
                    if (uv9Var.u0 && !uv9Var.T && !uv9Var.I0 && uv9Var.s0 && mb6.e(512) && (bitmap = uv9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = uv9.b(0, bitmap);
                        int b3 = uv9.b(2, bitmap);
                        bitmap.recycle();
                        int i = uv9Var.z0;
                        int i2 = uv9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            uv9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            uv9Var.C0 = i2;
                            uv9Var.D0 = b2;
                            uv9Var.E0 = b3;
                            uv9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                uv9Var.q();
                return;
            case 5:
                uv9Var.dismiss();
                return;
            case 6:
                uv9Var.a0 = false;
                uv9Var.k(!uv9Var.n0, true);
                return;
            case 7:
                if (uv9Var.K.I) {
                    uv9Var.j();
                    return;
                } else {
                    uv9Var.k(false, true);
                    return;
                }
            default:
                uv9 uv9Var2 = uv9.Q0;
                uv9Var.u();
                return;
        }
    }
}
