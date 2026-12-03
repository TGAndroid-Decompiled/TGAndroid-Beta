package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class pgf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final fef e;
    public ComponentName f;
    public final rkf h;

    public pgf(rkf rkfVar, fef fefVar) {
        this.h = rkfVar;
        this.e = fefVar;
    }

    public final su2 a(String str) {
        try {
            Intent a = jid.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(qsd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                rkf rkfVar = this.h;
                vu2 vu2Var = rkfVar.d;
                Context context = rkfVar.b;
                fef fefVar = this.e;
                boolean N = vu2Var.N(context, str, a, this, 4225);
                this.c = N;
                if (N) {
                    rkfVar.c.sendMessageDelayed(rkfVar.c.obtainMessage(1, fefVar), rkfVar.f);
                    return su2.f;
                }
                this.b = (byte) 2;
                try {
                    rkfVar.d.L(rkfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new su2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (yhd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rkf rkfVar = this.h;
        synchronized (rkfVar.a) {
            rkfVar.c.removeMessages(1, this.e);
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
        rkf rkfVar = this.h;
        synchronized (rkfVar.a) {
            rkfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
