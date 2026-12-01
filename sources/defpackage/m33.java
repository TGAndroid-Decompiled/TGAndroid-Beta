package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class m33 implements np6, oy3 {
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
    public final op6 a(dp dpVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = pj7.h(((jq4) dpVar.c).t);
            bld.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(mhc.K(h)));
            px pxVar = new px(new ox(h, (byte) 0), new ox(h, (byte) 1));
            pxVar.b = true;
            return pxVar.a(dpVar);
        }
        return new dk7((byte) 27).a(dpVar);
    }

    @Override
    public final void b(xpe xpeVar) {
        os2 os2Var = new os2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), os2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new kw2(this, xpeVar, threadPoolExecutor, (byte) 20));
    }

    public final Object c(Context context, x23 x23Var, y38 y38Var) {
        jb1 jb1Var = new jb1(1, tve.a(y38Var));
        jb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        jb1Var.u(new k33(cancellationSignal, (byte) 0));
        xl6 xl6Var = new xl6(jb1Var, (byte) 22);
        hc hcVar = new hc((byte) 1);
        context.getClass();
        p33 a = b43.a(new b43(this.a, (byte) 0), x23Var);
        if (a == null) {
            xl6Var.a(new y13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            xl6Var.a(new y13("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, x23Var, cancellationSignal, hcVar, xl6Var);
        }
        return jb1Var.q();
    }

    public final void d(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        executor.getClass();
        p33 a = b43.a(new b43(context, (byte) 0), ox4Var);
        if (a == null) {
            l33Var.a(new lx4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, ox4Var, cancellationSignal, executor, l33Var);
        }
    }
}
