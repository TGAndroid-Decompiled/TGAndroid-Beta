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
public final class qh1 implements Runnable {
    public final byte a;
    public final Context b;

    public qh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                e21.u(context, ki6.M0(2131752443, null));
                return;
            case 1:
                aje.H(context, false);
                return;
            case 2:
                new up2(context).show();
                return;
            case 3:
                rh5.k(context);
                return;
            case 4:
                e21.u(context, ki6.M0(2131744419, null));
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
                    handler = e39.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new qh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new qh1(context, (byte) 8));
                return;
            case 8:
                seg.b(context, new lc((byte) 1), seg.a, false);
                return;
            case 9:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 10:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 11:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 12:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 13:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 14:
                e21.u(context, "https://promote.telegram.org/guidelines");
                return;
            case 15:
                new up2(context).show();
                return;
            case 16:
                e21.u(context, ki6.M0(2131744419, null));
                return;
            case 17:
                e21.u(context, ki6.M0(2131744419, null));
                return;
            case 18:
                e21.u(context, ki6.M0(2131747299, null));
                return;
            case 19:
                e21.u(context, ki6.M0(2131744472, null));
                return;
            case 20:
                e21.u(context, ki6.M0(2131744419, null));
                return;
            case 21:
                e21.u(context, ki6.M0(2131744497, null));
                return;
            case 22:
                Activity X2 = nm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, gb6.h1(10)));
                    return;
                }
                return;
            case 23:
                Activity X3 = nm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, gb6.h1(9)));
                    return;
                }
                return;
            case 24:
                new up2(context).show();
                return;
            case 25:
                e21.w(context, ki6.M0(2131743645, null), false);
                return;
            case 26:
                e21.w(context, ki6.M0(2131743645, null), false);
                return;
            case 27:
                new eof(context.getApplicationContext(), 2131232851, 46, new sd((byte) 10));
                return;
            case 28:
                e21.u(context, ki6.M0(2131742289, null));
                return;
            default:
                z.d(context);
                return;
        }
    }

    public qh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
