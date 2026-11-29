package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class vk0 implements go6, ly3 {
    public final Context a;

    public vk0(Context context, byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk0.f(np4):int");
    }

    @Override
    public final ho6 a(eq eqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = hi7.h(((np4) eqVar.c).t);
            rid.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ifc.K(h)));
            ry ryVar = new ry(new qy(h, (byte) 0), new qy(h, (byte) 1));
            ryVar.b = true;
            return ryVar.a(eqVar);
        }
        return new vi7((byte) 27).a(eqVar);
    }

    @Override
    public final void b(ene eneVar) {
        rs2 rs2Var = new rs2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), rs2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new iw2(this, eneVar, threadPoolExecutor, (byte) 21));
    }

    public final Object c(Context context, z23 z23Var, x18 x18Var) {
        xb1 xb1Var = new xb1(1, hte.a(x18Var));
        xb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xb1Var.u(new m33(cancellationSignal, (byte) 0));
        n33 n33Var = new n33(xb1Var);
        lc lcVar = new lc((byte) 1);
        context.getClass();
        r33 a = ek0.a(new ek0(this.a, (byte) 1), z23Var);
        if (a == null) {
            n33Var.a(new a23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            n33Var.a(new a23("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, z23Var, cancellationSignal, lcVar, n33Var);
        }
        return xb1Var.q();
    }

    public final void d(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        executor.getClass();
        r33 a = ek0.a(new ek0(context, (byte) 1), sw4Var);
        if (a == null) {
            o33Var.a(new pw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, sw4Var, cancellationSignal, executor, o33Var);
        }
    }

    public final PackageInfo e(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public vk0(Context context, int i) {
        this.a = context;
    }
}
