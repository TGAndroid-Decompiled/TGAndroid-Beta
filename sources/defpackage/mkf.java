package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class mkf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final fi0 c;

    public mkf(fi0 fi0Var, boolean z) {
        this.c = fi0Var;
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
        mkf mkfVar;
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
                    mkfVar = this;
                    context.registerReceiver(mkfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    mkfVar = this;
                    context.registerReceiver(mkfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                mkfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, gi0 gi0Var, int i, kte kteVar, long j, boolean z) {
        t6e c;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            fi0 fi0Var = this.c;
            if (byteArray != null) {
                ylc ylcVar = (ylc) fi0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = t6e.a;
                synchronized (t6e.class) {
                    int i3 = t6e.a;
                    pje pjeVar = pje.c;
                    c = x8e.c();
                    int i4 = t6e.a;
                }
                ylcVar.k(lqe.n(byteArray2, c), j, z);
                return;
            }
            ((ylc) fi0Var.d).k(esd.b(23, i, gi0Var, null, kteVar), j, z);
        } catch (Throwable unused) {
            dqd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mkf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
