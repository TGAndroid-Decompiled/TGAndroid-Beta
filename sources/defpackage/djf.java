package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class djf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final tgf e;
    public ComponentName f;
    public final fnf h;

    public djf(fnf fnfVar, tgf tgfVar) {
        this.h = fnfVar;
        this.e = tgfVar;
    }

    public final bv2 a(String str) {
        try {
            Intent a = xkd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(dvd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                fnf fnfVar = this.h;
                ev2 ev2Var = fnfVar.d;
                Context context = fnfVar.b;
                tgf tgfVar = this.e;
                boolean c = ev2Var.c(context, str, a, this, 4225);
                this.c = c;
                if (c) {
                    fnfVar.c.sendMessageDelayed(fnfVar.c.obtainMessage(1, tgfVar), fnfVar.f);
                    return bv2.f;
                }
                this.b = (byte) 2;
                try {
                    fnfVar.d.b(fnfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new bv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (mkd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fnf fnfVar = this.h;
        synchronized (fnfVar.a) {
            fnfVar.c.removeMessages(1, this.e);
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
        fnf fnfVar = this.h;
        synchronized (fnfVar.a) {
            fnfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
