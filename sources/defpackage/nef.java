package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class nef implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final dcf e;
    public ComponentName f;
    public final pif h;

    public nef(pif pifVar, dcf dcfVar) {
        this.h = pifVar;
        this.e = dcfVar;
    }

    public final gt2 a(String str) {
        try {
            Intent a = hgd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(nqd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                pif pifVar = this.h;
                o15 o15Var = pifVar.d;
                Context context = pifVar.b;
                dcf dcfVar = this.e;
                boolean L = o15Var.L(context, str, a, this, 4225);
                this.c = L;
                if (L) {
                    pifVar.c.sendMessageDelayed(pifVar.c.obtainMessage(1, dcfVar), pifVar.f);
                    return gt2.f;
                }
                this.b = (byte) 2;
                try {
                    pifVar.d.K(pifVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new gt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (wfd e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pif pifVar = this.h;
        synchronized (pifVar.a) {
            pifVar.c.removeMessages(1, this.e);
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
        pif pifVar = this.h;
        synchronized (pifVar.a) {
            pifVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
