package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class jz9 implements Runnable {
    public final byte a;
    public final c0a b;

    public jz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.e();
                return;
            case 1:
                LaunchActivity launchActivity = c0aVar.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !g0a.c()) {
                    g0a.d(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = c0aVar.x;
                if (!c0aVar.u0 && !c0aVar.J0) {
                    if (bf2.w(14, c0aVar.d)) {
                        textView.setText(bm.V2(hi6.M0(2131747809, null)));
                    } else {
                        TLRPC.Chat chat = c0aVar.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(hi6.a0(null, null, 2131747808, str));
                    }
                    c0aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    ct8.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!c0aVar.J0) {
                    bm.g3(c0aVar.N0, 2000L);
                    if (c0aVar.u0 && !c0aVar.T && !c0aVar.I0 && c0aVar.s0 && ye6.e(512) && (bitmap = c0aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = c0a.b(0, bitmap);
                        int b3 = c0a.b(2, bitmap);
                        bitmap.recycle();
                        int i = c0aVar.z0;
                        int i2 = c0aVar.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            c0aVar.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            c0aVar.C0 = i2;
                            c0aVar.D0 = b2;
                            c0aVar.E0 = b3;
                            c0aVar.F0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                c0aVar.q();
                return;
            case 5:
                c0aVar.dismiss();
                return;
            case 6:
                c0aVar.a0 = false;
                c0aVar.k(!c0aVar.n0, true);
                return;
            case 7:
                if (c0aVar.K.I) {
                    c0aVar.j();
                    return;
                } else {
                    c0aVar.k(false, true);
                    return;
                }
            default:
                c0a c0aVar2 = c0a.Q0;
                c0aVar.u();
                return;
        }
    }
}
