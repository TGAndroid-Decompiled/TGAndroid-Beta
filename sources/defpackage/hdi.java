package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class hdi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final ek0 c;

    public hdi(ek0 ek0Var, boolean z) {
        this.c = ek0Var;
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
        hdi hdiVar;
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
                    hdiVar = this;
                    context.registerReceiver(hdiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    hdiVar = this;
                    context.registerReceiver(hdiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                hdiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fk0 fk0Var, int i, emh emhVar, long j, boolean z) {
        rzg b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ek0 ek0Var = this.c;
            if (byteArray != null) {
                cj9 cj9Var = (cj9) ek0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = rzg.a;
                synchronized (rzg.class) {
                    int i3 = rzg.a;
                    kch kchVar = kch.c;
                    b = u1h.b();
                    int i4 = rzg.a;
                }
                cj9Var.i1(gjh.n(byteArray2, b), j, z);
                return;
            }
            ((cj9) ek0Var.d).i1(elg.b(23, i, fk0Var, null, emhVar), j, z);
        } catch (Throwable unused) {
            djg.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hdi.onReceive(android.content.Context, android.content.Intent):void");
    }
}
