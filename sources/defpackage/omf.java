package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class omf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final ej0 c;

    public omf(ej0 ej0Var, boolean z) {
        this.c = ej0Var;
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
        omf omfVar;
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
                    omfVar = this;
                    context.registerReceiver(omfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    omfVar = this;
                    context.registerReceiver(omfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                omfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fj0 fj0Var, int i, kve kveVar, long j, boolean z) {
        v8e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ej0 ej0Var = this.c;
            if (byteArray != null) {
                qib qibVar = (qib) ej0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = v8e.a;
                synchronized (v8e.class) {
                    int i3 = v8e.a;
                    qle qleVar = qle.c;
                    b = yae.b();
                    int i4 = v8e.a;
                }
                qibVar.A(mse.n(byteArray2, b), j, z);
                return;
            }
            ((qib) ej0Var.d).A(hud.b(23, i, fj0Var, null, kveVar), j, z);
        } catch (Throwable unused) {
            gsd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.omf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
