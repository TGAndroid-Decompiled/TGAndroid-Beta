package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class blf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final rif e;
    public ComponentName f;
    public final dpf h;

    public blf(dpf dpfVar, rif rifVar) {
        this.h = dpfVar;
        this.e = rifVar;
    }

    public final mv2 a(String str) {
        try {
            Intent a = wmd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(cxd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                dpf dpfVar = this.h;
                pv2 pv2Var = dpfVar.d;
                Context context = dpfVar.b;
                rif rifVar = this.e;
                boolean Y = pv2Var.Y(context, str, a, this, 4225);
                this.c = Y;
                if (Y) {
                    dpfVar.c.sendMessageDelayed(dpfVar.c.obtainMessage(1, rifVar), dpfVar.f);
                    return mv2.f;
                }
                this.b = (byte) 2;
                try {
                    dpfVar.d.X(dpfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new mv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (lmd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        dpf dpfVar = this.h;
        synchronized (dpfVar.a) {
            dpfVar.c.removeMessages(1, this.e);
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
        dpf dpfVar = this.h;
        synchronized (dpfVar.a) {
            dpfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
