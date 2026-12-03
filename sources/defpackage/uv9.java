package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uv9 implements Runnable {
    public final byte a;
    public final nw9 b;

    public uv9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = nw9Var.a;
                Typeface typeface = ol.a;
                if (Settings.canDrawOverlays(launchActivity) && !sw9.e()) {
                    sw9.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = nw9Var.x;
                if (!nw9Var.u0 && !nw9Var.J0) {
                    if (ne2.w(14, nw9Var.d)) {
                        textView.setText(ol.T2(of6.M0(2131747881, null)));
                    } else {
                        TLRPC.Chat chat = nw9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(of6.a0(null, null, 2131747880, str));
                    }
                    nw9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    np8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!nw9Var.J0) {
                    ol.e3(nw9Var.N0, 2000L);
                    if (nw9Var.u0 && !nw9Var.T && !nw9Var.I0 && nw9Var.s0 && fc6.e(512) && (bitmap = nw9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = nw9.b(0, bitmap);
                        int b3 = nw9.b(2, bitmap);
                        bitmap.recycle();
                        int i = nw9Var.z0;
                        int i2 = nw9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            nw9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            nw9Var.C0 = i2;
                            nw9Var.D0 = b2;
                            nw9Var.E0 = b3;
                            nw9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                nw9Var.q();
                return;
            case 5:
                nw9Var.dismiss();
                return;
            case 6:
                nw9Var.a0 = false;
                nw9Var.k(!nw9Var.n0, true);
                return;
            case 7:
                if (nw9Var.K.I) {
                    nw9Var.j();
                    return;
                } else {
                    nw9Var.k(false, true);
                    return;
                }
            default:
                nw9 nw9Var2 = nw9.Q0;
                nw9Var.u();
                return;
        }
    }
}
