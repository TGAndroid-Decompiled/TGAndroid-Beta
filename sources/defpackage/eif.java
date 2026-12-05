package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class eif implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final uff e;
    public ComponentName f;
    public final gmf h;

    public eif(gmf gmfVar, uff uffVar) {
        this.h = gmfVar;
        this.e = uffVar;
    }

    public final su2 a(String str) {
        try {
            Intent a = yjd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(gud.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                gmf gmfVar = this.h;
                p35 p35Var = gmfVar.d;
                Context context = gmfVar.b;
                uff uffVar = this.e;
                boolean S = p35Var.S(context, str, a, this, 4225);
                this.c = S;
                if (S) {
                    gmfVar.c.sendMessageDelayed(gmfVar.c.obtainMessage(1, uffVar), gmfVar.f);
                    return su2.f;
                }
                this.b = (byte) 2;
                try {
                    gmfVar.d.Q(gmfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new su2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (njd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gmf gmfVar = this.h;
        synchronized (gmfVar.a) {
            gmfVar.c.removeMessages(1, this.e);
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
        gmf gmfVar = this.h;
        synchronized (gmfVar.a) {
            gmfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
