package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fv9 implements Runnable {
    public final byte a;
    public final yv9 b;

    public fv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = yv9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !dw9.e()) {
                    dw9.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = yv9Var.x;
                if (!yv9Var.u0 && !yv9Var.J0) {
                    if (ae2.w(14, yv9Var.d)) {
                        textView.setText(gl.T2(ue6.M0(2131747884, null)));
                    } else {
                        TLRPC.Chat chat = yv9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(ue6.a0(null, null, 2131747883, str));
                    }
                    yv9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    zo8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!yv9Var.J0) {
                    gl.e3(yv9Var.N0, 2000L);
                    if (yv9Var.u0 && !yv9Var.T && !yv9Var.I0 && yv9Var.s0 && mb6.e(512) && (bitmap = yv9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = yv9.b(0, bitmap);
                        int b3 = yv9.b(2, bitmap);
                        bitmap.recycle();
                        int i = yv9Var.z0;
                        int i2 = yv9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            yv9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            yv9Var.C0 = i2;
                            yv9Var.D0 = b2;
                            yv9Var.E0 = b3;
                            yv9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                yv9Var.q();
                return;
            case 5:
                yv9Var.dismiss();
                return;
            case 6:
                yv9Var.a0 = false;
                yv9Var.k(!yv9Var.n0, true);
                return;
            case 7:
                if (yv9Var.K.I) {
                    yv9Var.j();
                    return;
                } else {
                    yv9Var.k(false, true);
                    return;
                }
            default:
                yv9 yv9Var2 = yv9.Q0;
                yv9Var.u();
                return;
        }
    }
}
