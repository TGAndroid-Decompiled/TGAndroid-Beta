package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class f43 implements hq6, iz3 {
    public final Context a;

    public f43(Context context, byte b) {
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
    public final iq6 a(qp qpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = jk7.h(((dr4) qpVar.c).t);
            bmd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(hic.K(h)));
            dy dyVar = new dy(new cy(h, (byte) 0), new cy(h, (byte) 1));
            dyVar.b = true;
            return dyVar.a(qpVar);
        }
        return new xk7((byte) 27).a(qpVar);
    }

    @Override
    public final void b(wqe wqeVar) {
        gt2 gt2Var = new gt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), gt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new dx2(this, wqeVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, q33 q33Var, o48 o48Var) {
        vb1 vb1Var = new vb1(1, rwe.a(o48Var));
        vb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        vb1Var.u(new d43(cancellationSignal, (byte) 0));
        if9 if9Var = new if9(vb1Var, (byte) 22);
        pc pcVar = new pc((byte) 1);
        context.getClass();
        i43 b = u43.b(new u43(this.a), q33Var);
        if (b == null) {
            if9Var.a(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            if9Var.a(new r23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, q33Var, cancellationSignal, pcVar, if9Var);
        }
        return vb1Var.q();
    }

    public final void d(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        executor.getClass();
        i43 b = u43.b(new u43(context), jy4Var);
        if (b == null) {
            e43Var.a(new gy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, jy4Var, cancellationSignal, executor, e43Var);
        }
    }
}
