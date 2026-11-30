package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class vj0 implements po6, rx3 {
    public final Context a;

    public vj0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            case 2:
            default:
                context.getClass();
                this.a = context;
                return;
            case 3:
                this.a = context.getApplicationContext();
                return;
        }
    }

    public static int f(defpackage.np4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj0.f(np4):int");
    }

    @Override
    public final qo6 a(ep epVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = oi7.h(((np4) epVar.c).t);
            xjd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(egc.K(h)));
            qx qxVar = new qx(new px(h, (byte) 0), new px(h, (byte) 1));
            qxVar.b = true;
            return qxVar.a(epVar);
        }
        return new cj7((byte) 27).a(epVar);
    }

    @Override
    public final void b(qoe qoeVar) {
        vr2 vr2Var = new vr2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), vr2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new nv2(this, qoeVar, threadPoolExecutor, (byte) 21));
    }

    public final Object c(Context context, d23 d23Var, u28 u28Var) {
        xa1 xa1Var = new xa1(1, pue.a(u28Var));
        xa1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xa1Var.u(new q23(cancellationSignal, (byte) 0));
        r23 r23Var = new r23(xa1Var);
        ic icVar = new ic((byte) 1);
        context.getClass();
        v23 a = ej0.a(new ej0(this.a, (byte) 1), d23Var);
        if (a == null) {
            r23Var.a(new f13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            r23Var.a(new f13("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, d23Var, cancellationSignal, icVar, r23Var);
        }
        return xa1Var.q();
    }

    public final void d(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        executor.getClass();
        v23 a = ej0.a(new ej0(context, (byte) 1), sw4Var);
        if (a == null) {
            s23Var.a(new pw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, sw4Var, cancellationSignal, executor, s23Var);
        }
    }

    public final PackageInfo e(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public vj0(Context context, int i) {
        this.a = context;
    }
}
