package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class dt9 implements Runnable {
    public final byte a;
    public final wt9 b;

    public dt9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.e();
                return;
            case 1:
                LaunchActivity launchActivity = wt9Var.a;
                Typeface typeface = hm.a;
                if (Settings.canDrawOverlays(launchActivity) && !bu9.d()) {
                    bu9.e(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = wt9Var.x;
                if (!wt9Var.u0 && !wt9Var.J0) {
                    if (de2.w(14, wt9Var.d)) {
                        textView.setText(hm.S2(nd6.M0(2131747862, null)));
                    } else {
                        TLRPC.Chat chat = wt9Var.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(nd6.a0(null, null, 2131747861, str));
                    }
                    wt9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    um8.s(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!wt9Var.J0) {
                    hm.d3(wt9Var.N0, 2000L);
                    if (wt9Var.u0 && !wt9Var.T && !wt9Var.I0 && wt9Var.s0 && ga6.e(512) && (bitmap = wt9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = wt9.b(0, bitmap);
                        int b3 = wt9.b(2, bitmap);
                        bitmap.recycle();
                        int i = wt9Var.z0;
                        int i2 = wt9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            wt9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            wt9Var.C0 = i2;
                            wt9Var.D0 = b2;
                            wt9Var.E0 = b3;
                            wt9Var.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                wt9Var.q();
                return;
            case 5:
                wt9Var.dismiss();
                return;
            case 6:
                wt9Var.a0 = false;
                wt9Var.k(!wt9Var.n0, true);
                return;
            case 7:
                if (wt9Var.K.I) {
                    wt9Var.j();
                    return;
                } else {
                    wt9Var.k(false, true);
                    return;
                }
            default:
                wt9 wt9Var2 = wt9.Q0;
                wt9Var.u();
                return;
        }
    }
}
