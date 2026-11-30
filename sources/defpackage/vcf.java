package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class vcf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final laf e;
    public ComponentName f;
    public final xgf h;

    public vcf(xgf xgfVar, laf lafVar) {
        this.h = xgfVar;
        this.e = lafVar;
    }

    public final ft2 a(String str) {
        try {
            Intent a = ped.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(vod.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                xgf xgfVar = this.h;
                t05 t05Var = xgfVar.d;
                Context context = xgfVar.b;
                laf lafVar = this.e;
                boolean L = t05Var.L(context, str, a, this, 4225);
                this.c = L;
                if (L) {
                    xgfVar.c.sendMessageDelayed(xgfVar.c.obtainMessage(1, lafVar), xgfVar.f);
                    return ft2.f;
                }
                this.b = (byte) 2;
                try {
                    xgfVar.d.K(xgfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ft2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (eed e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xgf xgfVar = this.h;
        synchronized (xgfVar.a) {
            xgfVar.c.removeMessages(1, this.e);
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
        xgf xgfVar = this.h;
        synchronized (xgfVar.a) {
            xgfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
