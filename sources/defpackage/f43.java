package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class f43 implements gq6, iz3 {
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
    public final hq6 a(qp qpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = ik7.h(((cr4) qpVar.c).t);
            amd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(gic.K(h)));
            dy dyVar = new dy(new cy(h, (byte) 0), new cy(h, (byte) 1));
            dyVar.b = true;
            return dyVar.a(qpVar);
        }
        return new wk7((byte) 27).a(qpVar);
    }

    @Override
    public final void b(vqe vqeVar) {
        gt2 gt2Var = new gt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), gt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new dx2(this, vqeVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, q33 q33Var, n48 n48Var) {
        vb1 vb1Var = new vb1(1, qwe.a(n48Var));
        vb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        vb1Var.u(new d43(cancellationSignal, (byte) 0));
        hf9 hf9Var = new hf9(vb1Var, (byte) 22);
        pc pcVar = new pc((byte) 1);
        context.getClass();
        i43 b = u43.b(new u43(this.a), q33Var);
        if (b == null) {
            hf9Var.a(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            hf9Var.a(new r23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, q33Var, cancellationSignal, pcVar, hf9Var);
        }
        return vb1Var.q();
    }

    public final void d(Context context, iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        executor.getClass();
        i43 b = u43.b(new u43(context), iy4Var);
        if (b == null) {
            e43Var.a(new fy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, iy4Var, cancellationSignal, executor, e43Var);
        }
    }
}
