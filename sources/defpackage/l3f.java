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
public final class l3f extends k65 {
    public final ExecutorService F;
    public final dgd G;
    public final dgd H;
    public final dgd I;
    public final dgd J;
    public final dgd K;
    public final dgd L;
    public final dgd M;
    public final dgd N;
    public final dgd O;
    public final dgd P;
    public final v4f Q;

    public l3f(eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(14, eh4Var, q65Var, r65Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        v4f a = v4f.a(context);
        this.G = new dgd((byte) 8);
        this.H = new dgd((byte) 8);
        this.I = new dgd((byte) 8);
        this.J = new dgd((byte) 8);
        this.K = new dgd((byte) 8);
        this.L = new dgd((byte) 8);
        this.M = new dgd((byte) 8);
        this.N = new dgd((byte) 8);
        this.O = new dgd((byte) 8);
        this.P = new dgd((byte) 8);
        raf.h(unconfigurableExecutorService);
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
    public final void a(ph0 ph0Var) {
        int i;
        vud vudVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, j6e.a);
                    raf.i(ph0Var, "Connection progress callbacks cannot be null.");
                    this.o = ph0Var;
                    vudVar.sendMessage(vudVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                raf.i(ph0Var, "Connection progress callbacks cannot be null.");
                this.o = ph0Var;
                vudVar.sendMessage(vudVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(ph0Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        if (queryLocalInterface instanceof pie) {
            return (pie) queryLocalInterface;
        }
        return new iid(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override
    public final vb4[] f() {
        return byd.a;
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
