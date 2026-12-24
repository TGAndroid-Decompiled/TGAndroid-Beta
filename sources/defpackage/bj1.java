package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;
public final class bj1 implements Runnable {
    public final byte a;
    public final Context b;

    public bj1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = (byte) 6;
        this.b = context;
    }

    @Override
    public final void run() {
        Handler handler;
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                m31.u(context, xo6.M0(2131752443, null));
                return;
            case 1:
                l8c.H(context, false);
                return;
            case 2:
                new iq5(context).show();
                return;
            case 3:
                fn5.k(context);
                return;
            case 4:
                m31.u(context, xo6.M0(2131744416, null));
                return;
            case 5:
                Activity X = cn.X(context);
                if (X == null) {
                    X = LaunchActivity.O1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = dc9.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new bj1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new bj1(context, (byte) 8));
                return;
            case 8:
                a5e.b(context, new oc((byte) 1), a5e.a, false);
                return;
            case 9:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                m31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new iq5(context).show();
                return;
            case 16:
                m31.u(context, xo6.M0(2131744416, null));
                return;
            case 17:
                m31.u(context, xo6.M0(2131744416, null));
                return;
            case 18:
                m31.u(context, xo6.M0(2131747296, null));
                return;
            case 19:
                m31.u(context, xo6.M0(2131744469, null));
                return;
            case 20:
                m31.u(context, xo6.M0(2131744416, null));
                return;
            case 21:
                m31.u(context, xo6.M0(2131744494, null));
                return;
            case 22:
                Activity X2 = cn.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, rh6.h1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = cn.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, rh6.h1(9)));
                    return;
                }
                return;
            case 24:
                new iq5(context).show();
                return;
            case 25:
                m31.w(context, xo6.M0(2131743642, null), false);
                return;
            case 26:
                m31.w(context, xo6.M0(2131743642, null), false);
                return;
            case 27:
                new ked(context.getApplicationContext(), 2131232851, 46, new wd((byte) 10));
                return;
            case 28:
                m31.u(context, xo6.M0(2131742286, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public bj1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
