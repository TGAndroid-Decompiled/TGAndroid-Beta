package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class n0a implements Runnable {
    public final byte a;
    public final d1a b;

    public n0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.e();
                return;
            case 1:
                d1aVar.q();
                return;
            case 2:
                d1aVar.d0 = false;
                d1aVar.k(!d1aVar.q0, true);
                return;
            case 3:
                d1aVar.dismiss();
                return;
            case 4:
                if (d1aVar.N.L) {
                    d1aVar.j();
                    return;
                } else {
                    d1aVar.k(false, true);
                    return;
                }
            case 5:
                LaunchActivity launchActivity = d1aVar.a;
                Typeface typeface = nm.a;
                if (Settings.canDrawOverlays(launchActivity) && !h1a.e()) {
                    h1a.f(launchActivity);
                    return;
                }
                return;
            case 6:
                TextView textView = d1aVar.x;
                if (!d1aVar.x0 && !d1aVar.M0) {
                    if (qe2.w(14, d1aVar.d)) {
                        textView.setText(nm.X2(fj6.M0(2131747699, null)));
                    } else {
                        bxb bxbVar = d1aVar.d;
                        if (bxbVar != null) {
                            str = bxbVar.title;
                        } else {
                            str = "";
                        }
                        textView.setText(fj6.a0(null, null, 2131747698, str));
                    }
                    d1aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    nu8.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 7:
                if (!d1aVar.M0) {
                    nm.i3(d1aVar.Q0, 2000L);
                    if (d1aVar.x0 && !d1aVar.W && !d1aVar.L0 && d1aVar.v0 && tuh.e(512) && (bitmap = d1aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = d1a.b(0, bitmap);
                        int b3 = d1a.b(2, bitmap);
                        bitmap.recycle();
                        int i = d1aVar.C0;
                        int i2 = d1aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            d1aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            d1aVar.F0 = i2;
                            d1aVar.G0 = b2;
                            d1aVar.H0 = b3;
                            d1aVar.I0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                d1a d1aVar2 = d1a.T0;
                d1aVar.u();
                return;
        }
    }
}
