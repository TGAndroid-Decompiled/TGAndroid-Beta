package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class qff implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final gdf e;
    public ComponentName f;
    public final sjf h;

    public qff(sjf sjfVar, gdf gdfVar) {
        this.h = sjfVar;
        this.e = gdfVar;
    }

    public final zt2 a(String str) {
        try {
            Intent a = lhd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(rrd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                sjf sjfVar = this.h;
                l25 l25Var = sjfVar.d;
                Context context = sjfVar.b;
                gdf gdfVar = this.e;
                boolean S = l25Var.S(context, str, a, this, 4225);
                this.c = S;
                if (S) {
                    sjfVar.c.sendMessageDelayed(sjfVar.c.obtainMessage(1, gdfVar), sjfVar.f);
                    return zt2.f;
                }
                this.b = (byte) 2;
                try {
                    sjfVar.d.Q(sjfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new zt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (ahd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sjf sjfVar = this.h;
        synchronized (sjfVar.a) {
            sjfVar.c.removeMessages(1, this.e);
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
        sjf sjfVar = this.h;
        synchronized (sjfVar.a) {
            sjfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
