package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class mff implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final cdf e;
    public ComponentName f;
    public final ojf h;

    public mff(ojf ojfVar, cdf cdfVar) {
        this.h = ojfVar;
        this.e = cdfVar;
    }

    public final zt2 a(String str) {
        try {
            Intent a = hhd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(nrd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                ojf ojfVar = this.h;
                l25 l25Var = ojfVar.d;
                Context context = ojfVar.b;
                cdf cdfVar = this.e;
                boolean S = l25Var.S(context, str, a, this, 4225);
                this.c = S;
                if (S) {
                    ojfVar.c.sendMessageDelayed(ojfVar.c.obtainMessage(1, cdfVar), ojfVar.f);
                    return zt2.f;
                }
                this.b = (byte) 2;
                try {
                    ojfVar.d.Q(ojfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new zt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (wgd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ojf ojfVar = this.h;
        synchronized (ojfVar.a) {
            ojfVar.c.removeMessages(1, this.e);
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
        ojf ojfVar = this.h;
        synchronized (ojfVar.a) {
            ojfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
