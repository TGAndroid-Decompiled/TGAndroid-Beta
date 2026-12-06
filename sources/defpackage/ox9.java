package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ox9 implements Runnable {
    public final byte a;
    public final hy9 b;

    public ox9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = hy9Var.a;
                Typeface typeface = ul.a;
                if (Settings.canDrawOverlays(launchActivity) && !my9.d()) {
                    my9.e(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = hy9Var.x;
                if (!hy9Var.u0 && !hy9Var.J0) {
                    if (se2.w(14, hy9Var.d)) {
                        textView.setText(ul.U2(fg6.M0(2131747842, null)));
                    } else {
                        TLRPC.Chat chat = hy9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(fg6.a0(null, null, 2131747841, str));
                    }
                    hy9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    er8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!hy9Var.J0) {
                    ul.f3(hy9Var.N0, 2000L);
                    if (hy9Var.u0 && !hy9Var.T && !hy9Var.I0 && hy9Var.s0 && wc6.e(512) && (bitmap = hy9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = hy9.b(0, bitmap);
                        int b3 = hy9.b(2, bitmap);
                        bitmap.recycle();
                        int i = hy9Var.z0;
                        int i2 = hy9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            hy9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            hy9Var.C0 = i2;
                            hy9Var.D0 = b2;
                            hy9Var.E0 = b3;
                            hy9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                hy9Var.q();
                return;
            case 5:
                hy9Var.dismiss();
                return;
            case 6:
                hy9Var.a0 = false;
                hy9Var.k(!hy9Var.n0, true);
                return;
            case 7:
                if (hy9Var.K.I) {
                    hy9Var.j();
                    return;
                } else {
                    hy9Var.k(false, true);
                    return;
                }
            default:
                hy9 hy9Var2 = hy9.Q0;
                hy9Var.u();
                return;
        }
    }
}
