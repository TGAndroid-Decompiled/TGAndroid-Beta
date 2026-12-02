package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class pmf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final dj0 c;

    public pmf(dj0 dj0Var, boolean z) {
        this.c = dj0Var;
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
        pmf pmfVar;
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
                    pmfVar = this;
                    context.registerReceiver(pmfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    pmfVar = this;
                    context.registerReceiver(pmfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                pmfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ej0 ej0Var, int i, lve lveVar, long j, boolean z) {
        w8e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            dj0 dj0Var = this.c;
            if (byteArray != null) {
                qib qibVar = (qib) dj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = w8e.a;
                synchronized (w8e.class) {
                    int i3 = w8e.a;
                    rle rleVar = rle.c;
                    b = zae.b();
                    int i4 = w8e.a;
                }
                qibVar.A(nse.n(byteArray2, b), j, z);
                return;
            }
            ((qib) dj0Var.d).A(iud.b(23, i, ej0Var, null, lveVar), j, z);
        } catch (Throwable unused) {
            hsd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
