package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class llf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final qi0 c;

    public llf(qi0 qi0Var, boolean z) {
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
        llf llfVar;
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
                    llfVar = this;
                    context.registerReceiver(llfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    llfVar = this;
                    context.registerReceiver(llfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                llfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ri0 ri0Var, int i, jue jueVar, long j, boolean z) {
        t7e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            qi0 qi0Var = this.c;
            if (byteArray != null) {
                mob mobVar = (mob) qi0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = t7e.a;
                synchronized (t7e.class) {
                    int i3 = t7e.a;
                    oke okeVar = oke.c;
                    b = w9e.b();
                    int i4 = t7e.a;
                }
                mobVar.w(kre.n(byteArray2, b), j, z);
                return;
            }
            ((mob) qi0Var.d).w(ftd.b(23, i, ri0Var, null, jueVar), j, z);
        } catch (Throwable unused) {
            drd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.llf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
