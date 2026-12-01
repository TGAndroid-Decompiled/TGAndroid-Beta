package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class pff implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final fdf e;
    public ComponentName f;
    public final rjf h;

    public pff(rjf rjfVar, fdf fdfVar) {
        this.h = rjfVar;
        this.e = fdfVar;
    }

    public final zt2 a(String str) {
        try {
            Intent a = khd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(qrd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                rjf rjfVar = this.h;
                m25 m25Var = rjfVar.d;
                Context context = rjfVar.b;
                fdf fdfVar = this.e;
                boolean S = m25Var.S(context, str, a, this, 4225);
                this.c = S;
                if (S) {
                    rjfVar.c.sendMessageDelayed(rjfVar.c.obtainMessage(1, fdfVar), rjfVar.f);
                    return zt2.f;
                }
                this.b = (byte) 2;
                try {
                    rjfVar.d.Q(rjfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new zt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (zgd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rjf rjfVar = this.h;
        synchronized (rjfVar.a) {
            rjfVar.c.removeMessages(1, this.e);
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
        rjf rjfVar = this.h;
        synchronized (rjfVar.a) {
            rjfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
