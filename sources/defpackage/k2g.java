package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class k2g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final al0 c;

    public k2g(al0 al0Var, boolean z) {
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
        k2g k2gVar;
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
                    k2gVar = this;
                    context.registerReceiver(k2gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    k2gVar = this;
                    context.registerReceiver(k2gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                k2gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bl0 bl0Var, int i, ibf ibfVar, long j, boolean z) {
        uoe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            al0 al0Var = this.c;
            if (byteArray != null) {
                t7b t7bVar = (t7b) al0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = uoe.a;
                synchronized (uoe.class) {
                    int i3 = uoe.a;
                    o1f o1fVar = o1f.c;
                    b = xqe.b();
                    int i4 = uoe.a;
                }
                t7bVar.L(k8f.n(byteArray2, b), j, z);
                return;
            }
            ((t7b) al0Var.d).L(hae.b(23, i, bl0Var, null, ibfVar), j, z);
        } catch (Throwable unused) {
            f8e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2g.onReceive(android.content.Context, android.content.Intent):void");
    }
}
