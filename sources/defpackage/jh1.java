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
public final class jh1 implements Runnable {
    public final byte a;
    public final Context b;

    public jh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                v11.u(context, fi6.M0(2131752475, null));
                return;
            case 1:
                vxb.G(context, false);
                return;
            case 2:
                new ek5(context).show();
                return;
            case 3:
                ah5.k(context);
                return;
            case 4:
                v11.u(context, fi6.M0(2131744526, null));
                return;
            case 5:
                Activity X = bm.X(context);
                if (X == null) {
                    X = LaunchActivity.I1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = q39.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new jh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new jh1(context, (byte) 8));
                return;
            case 8:
                srd.b(context, new tc((byte) 1), srd.a, false);
                return;
            case 9:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                v11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new ek5(context).show();
                return;
            case 16:
                v11.u(context, fi6.M0(2131744526, null));
                return;
            case 17:
                v11.u(context, fi6.M0(2131744526, null));
                return;
            case 18:
                v11.u(context, fi6.M0(2131747376, null));
                return;
            case 19:
                v11.u(context, fi6.M0(2131744579, null));
                return;
            case 20:
                v11.u(context, fi6.M0(2131744526, null));
                return;
            case 21:
                v11.u(context, fi6.M0(2131744604, null));
                return;
            case 22:
                Activity X2 = bm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, za6.g1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = bm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, za6.g1(9)));
                    return;
                }
                return;
            case 24:
                new ek5(context).show();
                return;
            case 25:
                v11.w(context, fi6.M0(2131743752, null), false);
                return;
            case 26:
                v11.w(context, fi6.M0(2131743752, null), false);
                return;
            case 27:
                new b1d(context.getApplicationContext(), 2131232846, 46, new vc((byte) 10));
                return;
            case 28:
                v11.u(context, fi6.M0(2131742400, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public jh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
