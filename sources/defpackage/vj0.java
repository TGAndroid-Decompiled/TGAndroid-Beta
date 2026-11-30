package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class vj0 implements nn6, ox3 {
    public final Context a;

    public vj0(Context context, byte b) {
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
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static int e(defpackage.ip4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj0.e(ip4):int");
    }

    @Override
    public final on6 a(ep epVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = lh7.h(((ip4) epVar.c).t);
            bid.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(xec.K(h)));
            qx qxVar = new qx(new px(h, (byte) 0), new px(h, (byte) 1));
            qxVar.b = true;
            return qxVar.a(epVar);
        }
        return new zh7((byte) 27).a(epVar);
    }

    @Override
    public final void b(ome omeVar) {
        ur2 ur2Var = new ur2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ur2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new lv2(this, omeVar, threadPoolExecutor, (byte) 21));
    }

    public final Object c(Context context, c23 c23Var, n18 n18Var) {
        xa1 xa1Var = new xa1(1, use.a(n18Var));
        xa1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xa1Var.u(new p23(cancellationSignal, (byte) 0));
        kp9 kp9Var = new kp9(xa1Var, (byte) 23);
        hc hcVar = new hc((byte) 1);
        context.getClass();
        t23 b = ej0.b(new ej0(this.a, (byte) 1), c23Var);
        if (b == null) {
            kp9Var.B(new e13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            kp9Var.B(new e13("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, c23Var, cancellationSignal, hcVar, kp9Var);
        }
        return xa1Var.q();
    }

    public final void d(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        executor.getClass();
        t23 b = ej0.b(new ej0(context, (byte) 1), xv4Var);
        if (b == null) {
            q23Var.B(new uv4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, xv4Var, cancellationSignal, executor, q23Var);
        }
    }
}
