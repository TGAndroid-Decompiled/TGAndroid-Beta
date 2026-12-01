package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class olf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final qi0 c;

    public olf(qi0 qi0Var, boolean z) {
        this.c = qi0Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        int i;
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (true != this.b) {
                    i = 4;
                } else {
                    i = 2;
                }
                context.registerReceiver(this, intentFilter, i);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        olf olfVar;
        int i;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    if (true != this.b) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    olfVar = this;
                    context.registerReceiver(olfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    olfVar = this;
                    context.registerReceiver(olfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                olfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ri0 ri0Var, int i, mue mueVar, long j, boolean z) {
        w7e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            qi0 qi0Var = this.c;
            if (byteArray != null) {
                pob pobVar = (pob) qi0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = w7e.a;
                synchronized (w7e.class) {
                    int i3 = w7e.a;
                    rke rkeVar = rke.c;
                    b = z9e.b();
                    int i4 = w7e.a;
                }
                pobVar.w(nre.n(byteArray2, b), j, z);
                return;
            }
            ((pob) qi0Var.d).w(itd.b(23, i, ri0Var, null, mueVar), j, z);
        } catch (Throwable unused) {
            grd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.olf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
