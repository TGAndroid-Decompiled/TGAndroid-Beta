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
public final class cj1 implements Runnable {
    public final byte a;
    public final Context b;

    public cj1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                g31.u(context, qo6.M0(2131752443, null));
                return;
            case 1:
                ord.H(context, false);
                return;
            case 2:
                new zp5(context).show();
                return;
            case 3:
                wm5.k(context);
                return;
            case 4:
                g31.u(context, qo6.M0(2131744419, null));
                return;
            case 5:
                Activity X = an.X(context);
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
                    handler = zb9.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new cj1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new cj1(context, (byte) 8));
                return;
            case 8:
                jof.b(context, new oc((byte) 1), jof.a, false);
                return;
            case 9:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                g31.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new zp5(context).show();
                return;
            case 16:
                g31.u(context, qo6.M0(2131744419, null));
                return;
            case 17:
                g31.u(context, qo6.M0(2131744419, null));
                return;
            case 18:
                g31.u(context, qo6.M0(2131747299, null));
                return;
            case 19:
                g31.u(context, qo6.M0(2131744472, null));
                return;
            case 20:
                g31.u(context, qo6.M0(2131744419, null));
                return;
            case 21:
                g31.u(context, qo6.M0(2131744497, null));
                return;
            case 22:
                Activity X2 = an.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, kh6.h1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = an.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, kh6.h1(9)));
                    return;
                }
                return;
            case 24:
                new zp5(context).show();
                return;
            case 25:
                g31.w(context, qo6.M0(2131743645, null), false);
                return;
            case 26:
                g31.w(context, qo6.M0(2131743645, null), false);
                return;
            case 27:
                new rxe(context.getApplicationContext(), 2131232851, 46, new wd((byte) 10));
                return;
            case 28:
                g31.u(context, qo6.M0(2131742289, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public cj1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
