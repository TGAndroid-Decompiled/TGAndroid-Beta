package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class g43 implements iq6, jz3 {
    public final Context a;

    public g43(Context context, byte b) {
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
    public final jq6 a(rp rpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = jk7.h(((er4) rpVar.c).t);
            amd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(hic.K(h)));
            ey eyVar = new ey(new dy(h, (byte) 0), new dy(h, (byte) 1));
            eyVar.b = true;
            return eyVar.a(rpVar);
        }
        return new xk7((byte) 27).a(rpVar);
    }

    @Override
    public final void b(vqe vqeVar) {
        ht2 ht2Var = new ht2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ht2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ex2(this, vqeVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, r33 r33Var, o48 o48Var) {
        wb1 wb1Var = new wb1(1, qwe.a(o48Var));
        wb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        wb1Var.u(new e43(cancellationSignal, (byte) 0));
        if9 if9Var = new if9(wb1Var, (byte) 22);
        qc qcVar = new qc((byte) 1);
        context.getClass();
        j43 b = v43.b(new v43(this.a), r33Var);
        if (b == null) {
            if9Var.a(new s23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            if9Var.a(new s23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, r33Var, cancellationSignal, qcVar, if9Var);
        }
        return wb1Var.q();
    }

    public final void d(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        executor.getClass();
        j43 b = v43.b(new v43(context), ky4Var);
        if (b == null) {
            f43Var.a(new hy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, ky4Var, cancellationSignal, executor, f43Var);
        }
    }
}
