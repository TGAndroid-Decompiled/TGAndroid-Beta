package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class pu9 implements Runnable {
    public final byte a;
    public final ev9 b;

    public pu9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.e();
                return;
            case 1:
                ev9Var.q();
                return;
            case 2:
                ev9Var.d0 = false;
                ev9Var.k(!ev9Var.q0, true);
                return;
            case 3:
                ev9Var.dismiss();
                return;
            case 4:
                if (ev9Var.N.L) {
                    ev9Var.j();
                    return;
                } else {
                    ev9Var.k(false, true);
                    return;
                }
            case 5:
                LaunchActivity launchActivity = ev9Var.a;
                Typeface typeface = pm.a;
                if (Settings.canDrawOverlays(launchActivity) && !iv9.c()) {
                    iv9.d(launchActivity);
                    return;
                }
                return;
            case 6:
                TextView textView = ev9Var.x;
                if (!ev9Var.x0 && !ev9Var.M0) {
                    if (gd2.w(14, ev9Var.d)) {
                        textView.setText(pm.X2(rf6.M0(2131747699, null)));
                    } else {
                        iqb iqbVar = ev9Var.d;
                        if (iqbVar != null) {
                            str = iqbVar.title;
                        } else {
                            str = "";
                        }
                        textView.setText(rf6.a0(null, null, 2131747698, str));
                    }
                    ev9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    qp8.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 7:
                if (!ev9Var.M0) {
                    pm.i3(ev9Var.Q0, 2000L);
                    if (ev9Var.x0 && !ev9Var.W && !ev9Var.L0 && ev9Var.v0 && a3i.e(512) && (bitmap = ev9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = ev9.b(0, bitmap);
                        int b3 = ev9.b(2, bitmap);
                        bitmap.recycle();
                        int i = ev9Var.C0;
                        int i2 = ev9Var.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            ev9Var.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            ev9Var.F0 = i2;
                            ev9Var.G0 = b2;
                            ev9Var.H0 = b3;
                            ev9Var.I0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ev9 ev9Var2 = ev9.T0;
                ev9Var.u();
                return;
        }
    }
}
