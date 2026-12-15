package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class b53 implements ys6, e04 {
    public final Context a;

    public b53(Context context, byte b) {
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
    public final zs6 a(eq eqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = qm7.h(((fs4) eqVar.c).t);
            zpd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(gmc.K(h)));
            oy oyVar = new oy(new ny(h, (byte) 0), new ny(h, (byte) 1));
            oyVar.b = true;
            return oyVar.a(eqVar);
        }
        return new en7((byte) 27).a(eqVar);
    }

    @Override
    public final void b(vue vueVar) {
        bu2 bu2Var = new bu2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), bu2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new g33(this, vueVar, threadPoolExecutor, (byte) 18));
    }

    public final Object c(Context context, m43 m43Var, a88 a88Var) {
        jc1 jc1Var = new jc1(1, t0f.a(a88Var));
        jc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        jc1Var.u(new z43(cancellationSignal, (byte) 0));
        rjd rjdVar = new rjd(jc1Var);
        tc tcVar = new tc((byte) 1);
        context.getClass();
        e53 a = q53.a(new q53(this.a, (byte) 0), m43Var);
        if (a == null) {
            rjdVar.M(new n33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            rjdVar.M(new n33("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, m43Var, cancellationSignal, tcVar, rjdVar);
        }
        return jc1Var.q();
    }

    public final void d(Context context, oz4 oz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        executor.getClass();
        e53 a = q53.a(new q53(context, (byte) 0), oz4Var);
        if (a == null) {
            a53Var.M(new lz4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, oz4Var, cancellationSignal, executor, a53Var);
        }
    }
}
