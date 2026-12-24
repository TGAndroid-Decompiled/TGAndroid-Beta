package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class juf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final oj0 c;

    public juf(oj0 oj0Var, boolean z) {
        this.c = oj0Var;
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
        juf jufVar;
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
                    jufVar = this;
                    context.registerReceiver(jufVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    jufVar = this;
                    context.registerReceiver(jufVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                jufVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, pj0 pj0Var, int i, f3f f3fVar, long j, boolean z) {
        rge c;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            oj0 oj0Var = this.c;
            if (byteArray != null) {
                zob zobVar = (zob) oj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = rge.a;
                synchronized (rge.class) {
                    int i3 = rge.a;
                    lte lteVar = lte.c;
                    c = uie.c();
                    int i4 = rge.a;
                }
                zobVar.F(h0f.n(byteArray2, c), j, z);
                return;
            }
            ((zob) oj0Var.d).F(e2e.b(23, i, pj0Var, null, f3fVar), j, z);
        } catch (Throwable unused) {
            d0e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.juf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
