package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ky9 implements Runnable {
    public final byte a;
    public final dz9 b;

    public ky9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = dz9Var.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !hz9.d()) {
                    hz9.e(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = dz9Var.x;
                if (!dz9Var.u0 && !dz9Var.J0) {
                    if (we2.w(14, dz9Var.d)) {
                        textView.setText(bm.V2(kh6.M0(2131747833, null)));
                    } else {
                        TLRPC.Chat chat = dz9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(kh6.a0(null, null, 2131747832, str));
                    }
                    dz9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    js8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!dz9Var.J0) {
                    bm.g3(dz9Var.N0, 2000L);
                    if (dz9Var.u0 && !dz9Var.T && !dz9Var.I0 && dz9Var.s0 && be6.e(512) && (bitmap = dz9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = dz9.b(0, bitmap);
                        int b3 = dz9.b(2, bitmap);
                        bitmap.recycle();
                        int i = dz9Var.z0;
                        int i2 = dz9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            dz9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            dz9Var.C0 = i2;
                            dz9Var.D0 = b2;
                            dz9Var.E0 = b3;
                            dz9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                dz9Var.q();
                return;
            case 5:
                dz9Var.dismiss();
                return;
            case 6:
                dz9Var.a0 = false;
                dz9Var.k(!dz9Var.n0, true);
                return;
            case 7:
                if (dz9Var.K.I) {
                    dz9Var.j();
                    return;
                } else {
                    dz9Var.k(false, true);
                    return;
                }
            default:
                dz9 dz9Var2 = dz9.Q0;
                dz9Var.u();
                return;
        }
    }
}
