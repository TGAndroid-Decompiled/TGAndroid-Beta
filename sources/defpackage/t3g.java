package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class t3g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final al0 c;

    public t3g(al0 al0Var, boolean z) {
        this.c = al0Var;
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
        t3g t3gVar;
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
                    t3gVar = this;
                    context.registerReceiver(t3gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    t3gVar = this;
                    context.registerReceiver(t3gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                t3gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bl0 bl0Var, int i, rcf rcfVar, long j, boolean z) {
        dqe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            al0 al0Var = this.c;
            if (byteArray != null) {
                s8b s8bVar = (s8b) al0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = dqe.a;
                synchronized (dqe.class) {
                    int i3 = dqe.a;
                    x2f x2fVar = x2f.c;
                    b = gse.b();
                    int i4 = dqe.a;
                }
                s8bVar.L(t9f.n(byteArray2, b), j, z);
                return;
            }
            ((s8b) al0Var.d).L(pbe.b(23, i, bl0Var, null, rcfVar), j, z);
        } catch (Throwable unused) {
            o9e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3g.onReceive(android.content.Context, android.content.Intent):void");
    }
}
