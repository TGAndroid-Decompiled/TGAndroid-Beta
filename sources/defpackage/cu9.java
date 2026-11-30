package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class cu9 implements Runnable {
    public final byte a;
    public final vu9 b;

    public cu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = vu9Var.a;
                Typeface typeface = hl.a;
                if (Settings.canDrawOverlays(launchActivity) && !av9.d()) {
                    av9.e(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = vu9Var.x;
                if (!vu9Var.u0 && !vu9Var.J0) {
                    if (gd2.w(14, vu9Var.d)) {
                        textView.setText(hl.T2(xd6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = vu9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(xd6.a0(null, null, 2131747885, str));
                    }
                    vu9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    tn8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!vu9Var.J0) {
                    hl.e3(vu9Var.N0, 2000L);
                    if (vu9Var.u0 && !vu9Var.T && !vu9Var.I0 && vu9Var.s0 && oa6.e(512) && (bitmap = vu9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = vu9.b(0, bitmap);
                        int b3 = vu9.b(2, bitmap);
                        bitmap.recycle();
                        int i = vu9Var.z0;
                        int i2 = vu9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            vu9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            vu9Var.C0 = i2;
                            vu9Var.D0 = b2;
                            vu9Var.E0 = b3;
                            vu9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                vu9Var.q();
                return;
            case 5:
                vu9Var.dismiss();
                return;
            case 6:
                vu9Var.a0 = false;
                vu9Var.k(!vu9Var.n0, true);
                return;
            case 7:
                if (vu9Var.K.I) {
                    vu9Var.j();
                    return;
                } else {
                    vu9Var.k(false, true);
                    return;
                }
            default:
                vu9 vu9Var2 = vu9.Q0;
                vu9Var.u();
                return;
        }
    }
}
