package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class j7i implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final z4i e;
    public ComponentName f;
    public final kbi h;

    public j7i(kbi kbiVar, z4i z4iVar) {
        this.h = kbiVar;
        this.e = z4iVar;
    }

    public final vu2 a(String str) {
        try {
            Intent a = i9g.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(njg.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                kbi kbiVar = this.h;
                i75 i75Var = kbiVar.d;
                Context context = kbiVar.b;
                z4i z4iVar = this.e;
                boolean R = i75Var.R(context, str, a, this, 4225);
                this.c = R;
                if (R) {
                    kbiVar.c.sendMessageDelayed(kbiVar.c.obtainMessage(1, z4iVar), kbiVar.f);
                    return vu2.f;
                }
                this.b = (byte) 2;
                try {
                    kbiVar.d.Q(kbiVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new vu2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (x8g e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kbi kbiVar = this.h;
        synchronized (kbiVar.a) {
            kbiVar.c.removeMessages(1, this.e);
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
        kbi kbiVar = this.h;
        synchronized (kbiVar.a) {
            kbiVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
