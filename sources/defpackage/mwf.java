package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class mwf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final buf e;
    public ComponentName f;
    public final n0g h;

    public mwf(n0g n0gVar, buf bufVar) {
        this.h = n0gVar;
        this.e = bufVar;
    }

    public final tx2 a(String str) {
        try {
            Intent a = lyd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(p8e.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                n0g n0gVar = this.h;
                ob5 ob5Var = n0gVar.d;
                Context context = n0gVar.b;
                buf bufVar = this.e;
                boolean G = ob5Var.G(context, str, a, this, 4225);
                this.c = G;
                if (G) {
                    n0gVar.c.sendMessageDelayed(n0gVar.c.obtainMessage(1, bufVar), n0gVar.f);
                    return tx2.f;
                }
                this.b = (byte) 2;
                try {
                    n0gVar.d.F(n0gVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new tx2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (ayd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n0g n0gVar = this.h;
        synchronized (n0gVar.a) {
            n0gVar.c.removeMessages(1, this.e);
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
        n0g n0gVar = this.h;
        synchronized (n0gVar.a) {
            n0gVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
