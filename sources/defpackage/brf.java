package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class brf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final pj0 c;

    public brf(pj0 pj0Var, boolean z) {
        this.c = pj0Var;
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
        brf brfVar;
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
                    brfVar = this;
                    context.registerReceiver(brfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    brfVar = this;
                    context.registerReceiver(brfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                brfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, xze xzeVar, long j, boolean z) {
        ide b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray != null) {
                ugc ugcVar = (ugc) pj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = ide.a;
                synchronized (ide.class) {
                    int i3 = ide.a;
                    dqe dqeVar = dqe.c;
                    b = lfe.b();
                    int i4 = ide.a;
                }
                ugcVar.D(zwe.n(byteArray2, b), j, z);
                return;
            }
            ((ugc) pj0Var.d).D(uyd.b(23, i, qj0Var, null, xzeVar), j, z);
        } catch (Throwable unused) {
            swd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.brf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
