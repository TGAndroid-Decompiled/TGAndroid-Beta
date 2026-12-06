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
public final class eh1 implements Runnable {
    public final byte a;
    public final Context b;

    public eh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                q11.u(context, fg6.M0(2131752474, null));
                return;
            case 1:
                svb.J(context, false);
                return;
            case 2:
                new gi5(context).show();
                return;
            case 3:
                af5.k(context);
                return;
            case 4:
                q11.u(context, fg6.M0(2131744565, null));
                return;
            case 5:
                Activity X = ul.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    return;
                }
                return;
            case 6:
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = p19.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new eh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new eh1(context, (byte) 8));
                return;
            case 8:
                opd.b(context, new sc((byte) 1), opd.a, false);
                return;
            case 9:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                q11.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new gi5(context).show();
                return;
            case 16:
                q11.u(context, fg6.M0(2131744565, null));
                return;
            case 17:
                q11.u(context, fg6.M0(2131744565, null));
                return;
            case 18:
                q11.u(context, fg6.M0(2131747409, null));
                return;
            case 19:
                q11.u(context, fg6.M0(2131744618, null));
                return;
            case 20:
                q11.u(context, fg6.M0(2131744565, null));
                return;
            case 21:
                q11.u(context, fg6.M0(2131744643, null));
                return;
            case 22:
                Activity X2 = ul.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, z86.g1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = ul.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, z86.g1(9)));
                    return;
                }
                return;
            case 24:
                new gi5(context).show();
                return;
            case 25:
                q11.w(context, fg6.M0(2131743791, null), false);
                return;
            case 26:
                q11.w(context, fg6.M0(2131743791, null), false);
                return;
            case 27:
                new yyc(context.getApplicationContext(), 2131232843, 46, new uc((byte) 10));
                return;
            case 28:
                q11.u(context, fg6.M0(2131742443, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public eh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
