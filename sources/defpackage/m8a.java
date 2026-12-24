package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class m8a implements Runnable {
    public final byte a;
    public final f9a b;

    public m8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.e();
                return;
            case 1:
                LaunchActivity launchActivity = f9aVar.a;
                Typeface typeface = cn.a;
                if (Settings.canDrawOverlays(launchActivity) && !j9a.e()) {
                    j9a.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = f9aVar.x;
                if (!f9aVar.x0 && !f9aVar.M0) {
                    if (hh2.w(14, f9aVar.d)) {
                        textView.setText(cn.W2(xo6.M0(2131747729, null)));
                    } else {
                        TLRPC.Chat chat = f9aVar.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(xo6.a0(null, null, 2131747728, str));
                    }
                    f9aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    j19.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!f9aVar.M0) {
                    cn.h3(f9aVar.Q0, 2000L);
                    if (f9aVar.x0 && !f9aVar.W && !f9aVar.L0 && f9aVar.v0 && ol6.e(512) && (bitmap = f9aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = f9a.b(0, bitmap);
                        int b3 = f9a.b(2, bitmap);
                        bitmap.recycle();
                        int i = f9aVar.C0;
                        int i2 = f9aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            f9aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            f9aVar.F0 = i2;
                            f9aVar.G0 = b2;
                            f9aVar.H0 = b3;
                            f9aVar.I0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                f9aVar.q();
                return;
            case 5:
                f9aVar.dismiss();
                return;
            case 6:
                f9aVar.d0 = false;
                f9aVar.k(!f9aVar.q0, true);
                return;
            case 7:
                if (f9aVar.N.L) {
                    f9aVar.j();
                    return;
                } else {
                    f9aVar.k(false, true);
                    return;
                }
            default:
                f9a f9aVar2 = f9a.T0;
                f9aVar.u();
                return;
        }
    }
}
