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
public final class ch1 implements Runnable {
    public final byte a;
    public final Context b;

    public ch1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                j4h.u(context, rf6.M0(2131752443, null));
                return;
            case 1:
                ave.H(context, false);
                return;
            case 2:
                new ho2(context).show();
                return;
            case 3:
                we5.k(context);
                return;
            case 4:
                j4h.u(context, rf6.M0(2131744384, null));
                return;
            case 5:
                Activity X = pm.X(context);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = qz8.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new ch1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ch1(context, (byte) 8));
                return;
            case 8:
                cqg.b(context, new mc((byte) 1), cqg.a, false);
                return;
            case 9:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new ho2(context).show();
                return;
            case 16:
                j4h.u(context, rf6.M0(2131744384, null));
                return;
            case 17:
                j4h.u(context, rf6.M0(2131747266, null));
                return;
            case 18:
                j4h.u(context, rf6.M0(2131744384, null));
                return;
            case 19:
                j4h.u(context, rf6.M0(2131744437, null));
                return;
            case 20:
                j4h.u(context, rf6.M0(2131744384, null));
                return;
            case 21:
                j4h.u(context, rf6.M0(2131744462, null));
                return;
            case 22:
                Activity X2 = pm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, z76.h1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = pm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, z76.h1(9)));
                    return;
                }
                return;
            case 24:
                new ho2(context).show();
                return;
            case 25:
                j4h.w(context, rf6.M0(2131743609, null), false);
                return;
            case 26:
                j4h.w(context, rf6.M0(2131743609, null), false);
                return;
            case 27:
                new yzf(context.getApplicationContext(), 2131232851, 46, new ud((byte) 10));
                return;
            case 28:
                j4h.u(context, rf6.M0(2131742252, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public ch1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
