package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class f1a implements Runnable {
    public final byte a;
    public final y1a b;

    public f1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.e();
                return;
            case 1:
                LaunchActivity launchActivity = y1aVar.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !c2a.e()) {
                    c2a.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = y1aVar.x;
                if (!y1aVar.u0 && !y1aVar.J0) {
                    if (bf2.w(14, y1aVar.d)) {
                        textView.setText(bm.W2(wi6.M0(2131747760, null)));
                    } else {
                        TLRPC.Chat chat = y1aVar.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(wi6.a0(null, null, 2131747759, str));
                    }
                    y1aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    vu8.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!y1aVar.J0) {
                    bm.h3(y1aVar.N0, 2000L);
                    if (y1aVar.u0 && !y1aVar.T && !y1aVar.I0 && y1aVar.s0 && nf6.e(512) && (bitmap = y1aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = y1a.b(0, bitmap);
                        int b3 = y1a.b(2, bitmap);
                        bitmap.recycle();
                        int i = y1aVar.z0;
                        int i2 = y1aVar.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            y1aVar.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            y1aVar.C0 = i2;
                            y1aVar.D0 = b2;
                            y1aVar.E0 = b3;
                            y1aVar.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                y1aVar.q();
                return;
            case 5:
                y1aVar.dismiss();
                return;
            case 6:
                y1aVar.a0 = false;
                y1aVar.k(!y1aVar.n0, true);
                return;
            case 7:
                if (y1aVar.K.I) {
                    y1aVar.j();
                    return;
                } else {
                    y1aVar.k(false, true);
                    return;
                }
            default:
                y1a y1aVar2 = y1a.Q0;
                y1aVar.u();
                return;
        }
    }
}
