package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class ok0 implements ds6, qz3, gdd {
    public final Context a;

    public ok0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            case 2:
            default:
                this.a = context.getApplicationContext();
                return;
            case 3:
                this.a = context.getApplicationContext();
                return;
        }
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final es6 b(dq dqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = tl7.h(((sr4) dqVar.c).t);
            hod.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(nkc.K(h)));
            ny nyVar = new ny(new my(h, (byte) 0), new my(h, (byte) 1));
            nyVar.b = true;
            return nyVar.b(dqVar);
        }
        return new hm7((byte) 27).b(dqVar);
    }

    @Override
    public final void c(bte bteVar) {
        pt2 pt2Var = new pt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), pt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new d13(this, bteVar, threadPoolExecutor, (byte) 19));
    }

    public final Object d(Context context, z33 z33Var, z68 z68Var) {
        gc1 gc1Var = new gc1(1, zye.a(z68Var));
        gc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        gc1Var.u(new m43(cancellationSignal, (byte) 0));
        no6 no6Var = new no6(gc1Var);
        sc scVar = new sc((byte) 1);
        context.getClass();
        q43 a = c53.a(new c53(this.a, (byte) 0), z33Var);
        if (a == null) {
            no6Var.D(new a33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            no6Var.D(new a33("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, z33Var, cancellationSignal, scVar, no6Var);
        }
        return gc1Var.q();
    }

    public final void e(Context context, az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        executor.getClass();
        q43 a = c53.a(new c53(context, (byte) 0), az4Var);
        if (a == null) {
            n43Var.D(new xy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, az4Var, cancellationSignal, executor, n43Var);
        }
    }

    public ok0(Context context, int i) {
        this.a = context;
    }
}
