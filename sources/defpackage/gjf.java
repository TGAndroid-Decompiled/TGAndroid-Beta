package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class gjf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final fj0 c;

    public gjf(fj0 fj0Var, boolean z) {
        this.c = fj0Var;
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
        gjf gjfVar;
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
                    gjfVar = this;
                    context.registerReceiver(gjfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    gjfVar = this;
                    context.registerReceiver(gjfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                gjfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, gj0 gj0Var, int i, dse dseVar, long j, boolean z) {
        n5e d;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            fj0 fj0Var = this.c;
            if (byteArray != null) {
                nmb nmbVar = (nmb) fj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = n5e.a;
                synchronized (n5e.class) {
                    int i3 = n5e.a;
                    jie jieVar = jie.c;
                    d = r7e.d();
                    int i4 = n5e.a;
                }
                nmbVar.v(fpe.n(byteArray2, d), j, z);
                return;
            }
            ((nmb) fj0Var.d).v(yqd.b(23, i, gj0Var, null, dseVar), j, z);
        } catch (Throwable unused) {
            xod.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
