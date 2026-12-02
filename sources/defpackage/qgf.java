package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class qgf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final gef e;
    public ComponentName f;
    public final skf h;

    public qgf(skf skfVar, gef gefVar) {
        this.h = skfVar;
        this.e = gefVar;
    }

    public final ru2 a(String str) {
        try {
            Intent a = kid.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(rsd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                skf skfVar = this.h;
                uu2 uu2Var = skfVar.d;
                Context context = skfVar.b;
                gef gefVar = this.e;
                boolean N = uu2Var.N(context, str, a, this, 4225);
                this.c = N;
                if (N) {
                    skfVar.c.sendMessageDelayed(skfVar.c.obtainMessage(1, gefVar), skfVar.f);
                    return ru2.f;
                }
                this.b = (byte) 2;
                try {
                    skfVar.d.L(skfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ru2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (zhd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        skf skfVar = this.h;
        synchronized (skfVar.a) {
            skfVar.c.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.b = (byte) 1;
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        skf skfVar = this.h;
        synchronized (skfVar.a) {
            skfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
