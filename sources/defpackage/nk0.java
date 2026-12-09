package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class nk0 implements es6, sz3, ndd {
    public final Context a;

    public nk0(Context context, byte b) {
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
    public final fs6 b(dq dqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = gm7.h(((ur4) dqVar.c).t);
            ood.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(wkc.K(h)));
            oy oyVar = new oy(new ny(h, (byte) 0), new ny(h, (byte) 1));
            oyVar.b = true;
            return oyVar.b(dqVar);
        }
        return new um7((byte) 27).b(dqVar);
    }

    @Override
    public final void c(jte jteVar) {
        qt2 qt2Var = new qt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), qt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new nx2(this, jteVar, threadPoolExecutor, (byte) 20));
    }

    public final Object d(Context context, b43 b43Var, k78 k78Var) {
        gc1 gc1Var = new gc1(1, ize.a(k78Var));
        gc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        gc1Var.u(new o43(cancellationSignal, (byte) 0));
        a55 a55Var = new a55(gc1Var, (byte) 20);
        tc tcVar = new tc((byte) 1);
        context.getClass();
        s43 a = e53.a(new e53(this.a, (byte) 0), b43Var);
        if (a == null) {
            a55Var.F(new c33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            a55Var.F(new c33("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, b43Var, cancellationSignal, tcVar, a55Var);
        }
        return gc1Var.q();
    }

    public final void e(Context context, cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        executor.getClass();
        s43 a = e53.a(new e53(context, (byte) 0), cz4Var);
        if (a == null) {
            p43Var.F(new zy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, cz4Var, cancellationSignal, executor, p43Var);
        }
    }

    public nk0(Context context, int i) {
        this.a = context;
    }
}
