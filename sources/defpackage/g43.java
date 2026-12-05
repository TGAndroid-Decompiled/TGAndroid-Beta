package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class g43 implements tq6, kz3 {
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
    public final uq6 a(rp rpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = uk7.h(((mr4) rpVar.c).t);
            qnd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(wjc.K(h)));
            ey eyVar = new ey(new dy(h, (byte) 0), new dy(h, (byte) 1));
            eyVar.b = true;
            return eyVar.a(rpVar);
        }
        return new il7((byte) 27).a(rpVar);
    }

    @Override
    public final void b(lse lseVar) {
        ht2 ht2Var = new ht2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ht2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new dx2(this, lseVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, q33 q33Var, y58 y58Var) {
        wb1 wb1Var = new wb1(1, hye.a(y58Var));
        wb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        wb1Var.u(new d43(cancellationSignal, (byte) 0));
        e43 e43Var = new e43(wb1Var);
        qc qcVar = new qc((byte) 1);
        context.getClass();
        j43 r = qt9.r(new qt9(this.a), q33Var);
        if (r == null) {
            e43Var.a(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            e43Var.a(new r23("createCredential is not supported on this device", (byte) 3));
        } else {
            r.onCreateCredential(context, q33Var, cancellationSignal, qcVar, e43Var);
        }
        return wb1Var.q();
    }

    public final void d(Context context, sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        executor.getClass();
        j43 r = qt9.r(new qt9(context), sy4Var);
        if (r == null) {
            f43Var.a(new py4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            r.onGetCredential(context, sy4Var, cancellationSignal, executor, f43Var);
        }
    }
}
