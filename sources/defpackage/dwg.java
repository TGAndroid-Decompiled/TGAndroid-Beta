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
public final class dwg extends sb5 {
    public final ExecutorService F;
    public final e09 G;
    public final e09 H;
    public final e09 I;
    public final e09 J;
    public final e09 K;
    public final e09 L;
    public final e09 M;
    public final e09 N;
    public final e09 O;
    public final e09 P;
    public final nxg Q;

    public dwg(tl4 tl4Var, yb5 yb5Var, zb5 zb5Var, Context context, Looper looper) {
        super(14, tl4Var, yb5Var, zb5Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        nxg a = nxg.a(context);
        this.G = new e09((byte) 1);
        this.H = new e09((byte) 1);
        this.I = new e09((byte) 1);
        this.J = new e09((byte) 1);
        this.K = new e09((byte) 1);
        this.L = new e09((byte) 1);
        this.M = new e09((byte) 1);
        this.N = new e09((byte) 1);
        this.O = new e09((byte) 1);
        this.P = new e09((byte) 1);
        g4h.h(unconfigurableExecutorService);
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
    public final void a(yi0 yi0Var) {
        int i;
        pnf pnfVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, czf.a);
                    g4h.i(yi0Var, "Connection progress callbacks cannot be null.");
                    this.o = yi0Var;
                    pnfVar.sendMessage(pnfVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                g4h.i(yi0Var, "Connection progress callbacks cannot be null.");
                this.o = yi0Var;
                pnfVar.sendMessage(pnfVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(yi0Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        if (queryLocalInterface instanceof hbg) {
            return (hbg) queryLocalInterface;
        }
        return new ebf(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override
    public final ig4[] f() {
        return yvf.a;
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
            this.G.c(iBinder);
            this.H.c(iBinder);
            this.I.c(iBinder);
            this.K.c(iBinder);
            this.L.c(iBinder);
            this.M.c(iBinder);
            this.N.c(iBinder);
            this.O.c(iBinder);
            this.P.c(iBinder);
            this.J.c(iBinder);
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
