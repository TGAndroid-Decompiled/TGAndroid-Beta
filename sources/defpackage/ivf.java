package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class ivf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final xsf e;
    public ComponentName f;
    public final kzf h;

    public ivf(kzf kzfVar, xsf xsfVar) {
        this.h = kzfVar;
        this.e = xsfVar;
    }

    public final sw2 a(String str) {
        try {
            Intent a = gxd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(j7e.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                kzf kzfVar = this.h;
                ha5 ha5Var = kzfVar.d;
                Context context = kzfVar.b;
                xsf xsfVar = this.e;
                boolean E = ha5Var.E(context, str, a, this, 4225);
                this.c = E;
                if (E) {
                    kzfVar.c.sendMessageDelayed(kzfVar.c.obtainMessage(1, xsfVar), kzfVar.f);
                    return sw2.f;
                }
                this.b = (byte) 2;
                try {
                    kzfVar.d.C(kzfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new sw2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (vwd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kzf kzfVar = this.h;
        synchronized (kzfVar.a) {
            kzfVar.c.removeMessages(1, this.e);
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
        kzf kzfVar = this.h;
        synchronized (kzfVar.a) {
            kzfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
