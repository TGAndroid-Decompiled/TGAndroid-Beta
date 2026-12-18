package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class h1g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final ak0 c;

    public h1g(ak0 ak0Var, boolean z) {
        this.c = ak0Var;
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
        h1g h1gVar;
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
                    h1gVar = this;
                    context.registerReceiver(h1gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    h1gVar = this;
                    context.registerReceiver(h1gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                h1gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bk0 bk0Var, int i, eaf eafVar, long j, boolean z) {
        one b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ak0 ak0Var = this.c;
            if (byteArray != null) {
                iga igaVar = (iga) ak0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = one.a;
                synchronized (one.class) {
                    int i3 = one.a;
                    j0f j0fVar = j0f.c;
                    b = rpe.b();
                    int i4 = one.a;
                }
                igaVar.S(g7f.n(byteArray2, b), j, z);
                return;
            }
            ((iga) ak0Var.d).S(a9e.b(23, i, bk0Var, null, eafVar), j, z);
        } catch (Throwable unused) {
            z6e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1g.onReceive(android.content.Context, android.content.Intent):void");
    }
}
