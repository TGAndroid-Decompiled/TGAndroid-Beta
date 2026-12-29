package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class bhi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final ek0 c;

    public bhi(ek0 ek0Var, boolean z) {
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
        bhi bhiVar;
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
                    bhiVar = this;
                    context.registerReceiver(bhiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    bhiVar = this;
                    context.registerReceiver(bhiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                bhiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fk0 fk0Var, int i, yph yphVar, long j, boolean z) {
        l3h b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ek0 ek0Var = this.c;
            if (byteArray != null) {
                uk9 uk9Var = (uk9) ek0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = l3h.a;
                synchronized (l3h.class) {
                    int i3 = l3h.a;
                    egh eghVar = egh.c;
                    b = o5h.b();
                    int i4 = l3h.a;
                }
                uk9Var.h1(anh.n(byteArray2, b), j, z);
                return;
            }
            ((uk9) ek0Var.d).h1(yog.b(23, i, fk0Var, null, yphVar), j, z);
        } catch (Throwable unused) {
            xmg.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bhi.onReceive(android.content.Context, android.content.Intent):void");
    }
}
