package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class ik0 implements zq6, oz3 {
    public final Context a;

    public ik0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            case 2:
                this.a = context;
                return;
            case 3:
                this.a = context.getApplicationContext();
                return;
            default:
                this.a = context.getApplicationContext();
                return;
        }
    }

    @Override
    public final ar6 a(wp wpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = al7.h(((or4) wpVar.c).t);
            vnd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(dkc.K(h)));
            jy jyVar = new jy(new iy(h, (byte) 0), new iy(h, (byte) 1));
            jyVar.b = true;
            return jyVar.a(wpVar);
        }
        return new ol7((byte) 27).a(wpVar);
    }

    @Override
    public final void b(qse qseVar) {
        lt2 lt2Var = new lt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), lt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ix2(this, qseVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, v33 v33Var, f68 f68Var) {
        bc1 bc1Var = new bc1(1, lye.a(f68Var));
        bc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        bc1Var.u(new i43(cancellationSignal, (byte) 0));
        v35 v35Var = new v35(bc1Var, (byte) 20);
        sc scVar = new sc((byte) 1);
        context.getClass();
        m43 b = y43.b(new y43(this.a, (byte) 0), v33Var);
        if (b == null) {
            v35Var.F(new w23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            v35Var.F(new w23("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, v33Var, cancellationSignal, scVar, v35Var);
        }
        return bc1Var.q();
    }

    public final void d(Context context, yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        executor.getClass();
        m43 b = y43.b(new y43(context, (byte) 0), yy4Var);
        if (b == null) {
            j43Var.F(new vy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, yy4Var, cancellationSignal, executor, j43Var);
        }
    }
}
