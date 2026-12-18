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
public final class di1 implements Runnable {
    public final byte a;
    public final Context b;

    public di1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                l21.u(context, on6.M0(2131752475, null));
                return;
            case 1:
                j6c.G(context, false);
                return;
            case 2:
                new pd4(context).show();
                return;
            case 3:
                yl5.k(context);
                return;
            case 4:
                l21.u(context, on6.M0(2131744490, null));
                return;
            case 5:
                Activity X = cm.X(context);
                if (X == null) {
                    X = LaunchActivity.L1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = oa9.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new di1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new di1(context, (byte) 8));
                return;
            case 8:
                m2e.b(context, new tc((byte) 1), m2e.a, false);
                return;
            case 9:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                l21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new pd4(context).show();
                return;
            case 16:
                l21.u(context, on6.M0(2131744490, null));
                return;
            case 17:
                l21.u(context, on6.M0(2131744490, null));
                return;
            case 18:
                l21.u(context, on6.M0(2131747340, null));
                return;
            case 19:
                l21.u(context, on6.M0(2131744543, null));
                return;
            case 20:
                l21.u(context, on6.M0(2131744490, null));
                return;
            case 21:
                l21.u(context, on6.M0(2131744568, null));
                return;
            case 22:
                Activity X2 = cm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, ig6.g1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = cm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, ig6.g1(9)));
                    return;
                }
                return;
            case 24:
                new pd4(context).show();
                return;
            case 25:
                l21.w(context, on6.M0(2131743716, null), false);
                return;
            case 26:
                l21.w(context, on6.M0(2131743716, null), false);
                return;
            case 27:
                new xbd(context.getApplicationContext(), 2131232850, 46, new vc((byte) 10));
                return;
            case 28:
                l21.u(context, on6.M0(2131742362, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public di1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
