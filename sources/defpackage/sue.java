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
public final class sue extends t25 {
    public final ExecutorService F;
    public final yed G;
    public final yed H;
    public final yed I;
    public final yed J;
    public final yed K;
    public final yed L;
    public final yed M;
    public final yed N;
    public final yed O;
    public final yed P;
    public final cwe Q;

    public sue(ef4 ef4Var, a35 a35Var, b35 b35Var, Context context, Looper looper) {
        super(14, ef4Var, a35Var, b35Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        cwe a = cwe.a(context);
        this.G = new yed((byte) 4);
        this.H = new yed((byte) 4);
        this.I = new yed((byte) 4);
        this.J = new yed((byte) 4);
        this.K = new yed((byte) 4);
        this.L = new yed((byte) 4);
        this.M = new yed((byte) 4);
        this.N = new yed((byte) 4);
        this.O = new yed((byte) 4);
        this.P = new yed((byte) 4);
        w1f.h(unconfigurableExecutorService);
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
    public final void a(qg0 qg0Var) {
        int i;
        amd amdVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, oxd.a);
                    w1f.i(qg0Var, "Connection progress callbacks cannot be null.");
                    this.o = qg0Var;
                    amdVar.sendMessage(amdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                w1f.i(qg0Var, "Connection progress callbacks cannot be null.");
                this.o = qg0Var;
                amdVar.sendMessage(amdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(qg0Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        if (queryLocalInterface instanceof u9e) {
            return (u9e) queryLocalInterface;
        }
        return new n9d(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override
    public final ha4[] f() {
        return hpd.a;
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
            this.G.e(iBinder);
            this.H.e(iBinder);
            this.I.e(iBinder);
            this.K.e(iBinder);
            this.L.e(iBinder);
            this.M.e(iBinder);
            this.N.e(iBinder);
            this.O.e(iBinder);
            this.P.e(iBinder);
            this.J.e(iBinder);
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
