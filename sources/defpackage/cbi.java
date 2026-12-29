package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
public final class cbi implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final s8i e;
    public ComponentName f;
    public final efi h;

    public cbi(efi efiVar, s8i s8iVar) {
        this.h = efiVar;
        this.e = s8iVar;
    }

    public final wu2 a(String str) {
        try {
            Intent a = cdg.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(hng.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                efi efiVar = this.h;
                j75 j75Var = efiVar.d;
                Context context = efiVar.b;
                s8i s8iVar = this.e;
                boolean R = j75Var.R(context, str, a, this, 4225);
                this.c = R;
                if (R) {
                    efiVar.c.sendMessageDelayed(efiVar.c.obtainMessage(1, s8iVar), efiVar.f);
                    return wu2.f;
                }
                this.b = (byte) 2;
                try {
                    efiVar.d.Q(efiVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new wu2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (rcg e) {
            return e.a;
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        efi efiVar = this.h;
        synchronized (efiVar.a) {
            efiVar.c.removeMessages(1, this.e);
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
        efi efiVar = this.h;
        synchronized (efiVar.a) {
            efiVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
