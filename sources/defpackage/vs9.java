package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vs9 implements Runnable {
    public final byte a;
    public final ot9 b;

    public vs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = ot9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !st9.d()) {
                    st9.e(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = ot9Var.x;
                if (!ot9Var.u0 && !ot9Var.J0) {
                    if (fd2.w(14, ot9Var.d)) {
                        textView.setText(gl.T2(sc6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = ot9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(sc6.a0(null, null, 2131747885, str));
                    }
                    ot9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    km8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!ot9Var.J0) {
                    gl.e3(ot9Var.N0, 2000L);
                    if (ot9Var.u0 && !ot9Var.T && !ot9Var.I0 && ot9Var.s0 && l96.e(512) && (bitmap = ot9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = ot9.b(0, bitmap);
                        int b3 = ot9.b(2, bitmap);
                        bitmap.recycle();
                        int i = ot9Var.z0;
                        int i2 = ot9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            ot9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            ot9Var.C0 = i2;
                            ot9Var.D0 = b2;
                            ot9Var.E0 = b3;
                            ot9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ot9Var.q();
                return;
            case 5:
                ot9Var.dismiss();
                return;
            case 6:
                ot9Var.a0 = false;
                ot9Var.k(!ot9Var.n0, true);
                return;
            case 7:
                if (ot9Var.K.I) {
                    ot9Var.j();
                    return;
                } else {
                    ot9Var.k(false, true);
                    return;
                }
            default:
                ot9 ot9Var2 = ot9.Q0;
                ot9Var.u();
                return;
        }
    }
}
