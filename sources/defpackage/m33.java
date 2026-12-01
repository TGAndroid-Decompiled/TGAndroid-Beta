package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class m33 implements op6, py3 {
    public final Context a;

    public m33(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                return;
            case 2:
                this.a = context.getApplicationContext();
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    @Override
    public final pp6 a(dp dpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = pj7.h(((kq4) dpVar.c).t);
            ald.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(jhc.K(h)));
            px pxVar = new px(new ox(h, (byte) 0), new ox(h, (byte) 1));
            pxVar.b = true;
            return pxVar.a(dpVar);
        }
        return new dk7((byte) 27).a(dpVar);
    }

    @Override
    public final void b(wpe wpeVar) {
        os2 os2Var = new os2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), os2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new kw2(this, wpeVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, x23 x23Var, x38 x38Var) {
        jb1 jb1Var = new jb1(1, sve.a(x38Var));
        jb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        jb1Var.u(new k33(cancellationSignal, (byte) 0));
        yl6 yl6Var = new yl6(jb1Var, (byte) 22);
        hc hcVar = new hc((byte) 1);
        context.getClass();
        p33 a = b43.a(new b43(this.a, (byte) 0), x23Var);
        if (a == null) {
            yl6Var.a(new y13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            yl6Var.a(new y13("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, x23Var, cancellationSignal, hcVar, yl6Var);
        }
        return jb1Var.q();
    }

    public final void d(Context context, px4 px4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        executor.getClass();
        p33 a = b43.a(new b43(context, (byte) 0), px4Var);
        if (a == null) {
            l33Var.a(new mx4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, px4Var, cancellationSignal, executor, l33Var);
        }
    }
}
