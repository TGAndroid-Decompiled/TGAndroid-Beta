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
public final class rh1 implements Runnable {
    public final byte a;
    public final Context b;

    public rh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                f21.u(context, fj6.M0(2131752443, null));
                return;
            case 1:
                yle.H(context, false);
                return;
            case 2:
                new vp2(context).show();
                return;
            case 3:
                th5.k(context);
                return;
            case 4:
                f21.u(context, fj6.M0(2131744386, null));
                return;
            case 5:
                Activity X = nm.X(context);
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
                    handler = w49.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new rh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new rh1(context, (byte) 8));
                return;
            case 8:
                lig.b(context, new lc((byte) 1), lig.a, false);
                return;
            case 9:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                f21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new vp2(context).show();
                return;
            case 16:
                f21.u(context, fj6.M0(2131744386, null));
                return;
            case 17:
                f21.u(context, fj6.M0(2131744386, null));
                return;
            case 18:
                f21.u(context, fj6.M0(2131747266, null));
                return;
            case 19:
                f21.u(context, fj6.M0(2131744439, null));
                return;
            case 20:
                f21.u(context, fj6.M0(2131744386, null));
                return;
            case 21:
                f21.u(context, fj6.M0(2131744464, null));
                return;
            case 22:
                Activity X2 = nm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, kb6.h1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = nm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, kb6.h1(9)));
                    return;
                }
                return;
            case 24:
                new vp2(context).show();
                return;
            case 25:
                f21.w(context, fj6.M0(2131743611, null), false);
                return;
            case 26:
                f21.w(context, fj6.M0(2131743611, null), false);
                return;
            case 27:
                new yrf(context.getApplicationContext(), 2131232851, 46, new sd((byte) 10));
                return;
            case 28:
                f21.u(context, fj6.M0(2131742254, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public rh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
