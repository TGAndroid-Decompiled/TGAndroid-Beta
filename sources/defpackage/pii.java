package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class pii implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final fgi e;
    public ComponentName f;
    public final pmi h;

    public pii(pmi pmiVar, fgi fgiVar) {
        this.h = pmiVar;
        this.e = fgiVar;
    }

    public final gt2 a(String str) {
        try {
            Intent a = rkg.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(wug.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                pmi pmiVar = this.h;
                jt2 jt2Var = pmiVar.d;
                Context context = pmiVar.b;
                fgi fgiVar = this.e;
                boolean w = jt2Var.w(context, str, a, this, 4225);
                this.c = w;
                if (w) {
                    pmiVar.c.sendMessageDelayed(pmiVar.c.obtainMessage(1, fgiVar), pmiVar.f);
                    return gt2.f;
                }
                this.b = (byte) 2;
                try {
                    pmiVar.d.v(pmiVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new gt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (gkg e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pmi pmiVar = this.h;
        synchronized (pmiVar.a) {
            pmiVar.c.removeMessages(1, this.e);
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
        pmi pmiVar = this.h;
        synchronized (pmiVar.a) {
            pmiVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
