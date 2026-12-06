package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class jof extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final jj0 c;

    public jof(jj0 jj0Var, boolean z) {
        this.c = jj0Var;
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
        jof jofVar;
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
                    jofVar = this;
                    context.registerReceiver(jofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    jofVar = this;
                    context.registerReceiver(jofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                jofVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, kj0 kj0Var, int i, fxe fxeVar, long j, boolean z) {
        qae b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            jj0 jj0Var = this.c;
            if (byteArray != null) {
                bec becVar = (bec) jj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = qae.a;
                synchronized (qae.class) {
                    int i3 = qae.a;
                    lne lneVar = lne.c;
                    b = tce.b();
                    int i4 = qae.a;
                }
                becVar.B(hue.n(byteArray2, b), j, z);
                return;
            }
            ((bec) jj0Var.d).B(cwd.b(23, i, kj0Var, null, fxeVar), j, z);
        } catch (Throwable unused) {
            bud.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jof.onReceive(android.content.Context, android.content.Intent):void");
    }
}
