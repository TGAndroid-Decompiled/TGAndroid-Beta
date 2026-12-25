package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
public final class obf extends vb5 {
    public final ExecutorService F;
    public final yce G;
    public final yce H;
    public final yce I;
    public final yce J;
    public final yce K;
    public final yce L;
    public final yce M;
    public final yce N;
    public final yce O;
    public final yce P;
    public final ycf Q;

    public obf(yl4 yl4Var, bc5 bc5Var, cc5 cc5Var, Context context, Looper looper) {
        super(14, yl4Var, bc5Var, cc5Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        ycf a = ycf.a(context);
        this.G = new yce((byte) 2);
        this.H = new yce((byte) 2);
        this.I = new yce((byte) 2);
        this.J = new yce((byte) 2);
        this.K = new yce((byte) 2);
        this.L = new yce((byte) 2);
        this.M = new yce((byte) 2);
        this.N = new yce((byte) 2);
        this.O = new yce((byte) 2);
        this.P = new yce((byte) 2);
        rjf.h(unconfigurableExecutorService);
        this.F = unconfigurableExecutorService;
        this.Q = a;
        File file = new File(new File(context.getFilesDir(), "wearos_assets"), "streamtmp");
        file.mkdirs();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    @Override
    public final void a(bj0 bj0Var) {
        int i;
        z2e z2eVar = this.k;
        AtomicInteger atomicInteger = this.C;
        Context context = this.h;
        if (!v()) {
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                if (bundle != null) {
                    i = bundle.getInt("com.google.android.wearable.api.version", 0);
                } else {
                    i = 0;
                }
                if (i < 8600000) {
                    Log.w("WearableClient", "The Wear OS app is out of date. Requires API version 8600000 but found " + i);
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, nee.a);
                    rjf.i(bj0Var, "Connection progress callbacks cannot be null.");
                    this.o = bj0Var;
                    z2eVar.sendMessage(z2eVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                rjf.i(bj0Var, "Connection progress callbacks cannot be null.");
                this.o = bj0Var;
                z2eVar.sendMessage(z2eVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(bj0Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        if (queryLocalInterface instanceof sqe) {
            return (sqe) queryLocalInterface;
        }
        return new pqd(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override
    public final ng4[] f() {
        return ibe.a;
    }

    @Override
    public final int i() {
        return 8600000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override
    public final String o() {
        if (this.Q.b()) {
            return "com.google.android.wearable.app.cn";
        }
        return "com.google.android.gms";
    }

    @Override
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.l(iBinder);
            this.H.l(iBinder);
            this.I.l(iBinder);
            this.K.l(iBinder);
            this.L.l(iBinder);
            this.M.l(iBinder);
            this.N.l(iBinder);
            this.O.l(iBinder);
            this.P.l(iBinder);
            this.J.l(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override
    public final boolean v() {
        if (!this.Q.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean x() {
        return true;
    }
}
