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
public final class fye extends h55 {
    public final ExecutorService F;
    public final dk9 G;
    public final dk9 H;
    public final dk9 I;
    public final dk9 J;
    public final dk9 K;
    public final dk9 L;
    public final dk9 M;
    public final dk9 N;
    public final dk9 O;
    public final dk9 P;
    public final pze Q;

    public fye(rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(14, rg4Var, n55Var, o55Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        pze a = pze.a(context);
        this.G = new dk9((byte) 27);
        this.H = new dk9((byte) 27);
        this.I = new dk9((byte) 27);
        this.J = new dk9((byte) 27);
        this.K = new dk9((byte) 27);
        this.L = new dk9((byte) 27);
        this.M = new dk9((byte) 27);
        this.N = new dk9((byte) 27);
        this.O = new dk9((byte) 27);
        this.P = new dk9((byte) 27);
        o5f.h(unconfigurableExecutorService);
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
    public final void a(oh0 oh0Var) {
        int i;
        opd opdVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, b1e.a);
                    o5f.i(oh0Var, "Connection progress callbacks cannot be null.");
                    this.o = oh0Var;
                    opdVar.sendMessage(opdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                o5f.i(oh0Var, "Connection progress callbacks cannot be null.");
                this.o = oh0Var;
                opdVar.sendMessage(opdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(oh0Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        if (queryLocalInterface instanceof hde) {
            return (hde) queryLocalInterface;
        }
        return new add(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override
    public final ib4[] f() {
        return usd.a;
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
            this.G.r(iBinder);
            this.H.r(iBinder);
            this.I.r(iBinder);
            this.K.r(iBinder);
            this.L.r(iBinder);
            this.M.r(iBinder);
            this.N.r(iBinder);
            this.O.r(iBinder);
            this.P.r(iBinder);
            this.J.r(iBinder);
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
