package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class hdf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final xaf e;
    public ComponentName f;
    public final jhf h;

    public hdf(jhf jhfVar, xaf xafVar) {
        this.h = jhfVar;
        this.e = xafVar;
    }

    public final cu2 a(String str) {
        try {
            Intent a = bfd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(hpd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                jhf jhfVar = this.h;
                p15 p15Var = jhfVar.d;
                Context context = jhfVar.b;
                xaf xafVar = this.e;
                boolean L = p15Var.L(context, str, a, this, 4225);
                this.c = L;
                if (L) {
                    jhfVar.c.sendMessageDelayed(jhfVar.c.obtainMessage(1, xafVar), jhfVar.f);
                    return cu2.f;
                }
                this.b = (byte) 2;
                try {
                    jhfVar.d.K(jhfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new cu2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (qed e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jhf jhfVar = this.h;
        synchronized (jhfVar.a) {
            jhfVar.c.removeMessages(1, this.e);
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
        jhf jhfVar = this.h;
        synchronized (jhfVar.a) {
            jhfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
