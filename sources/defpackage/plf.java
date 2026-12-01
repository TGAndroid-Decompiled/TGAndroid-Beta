package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class plf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final qi0 c;

    public plf(qi0 qi0Var, boolean z) {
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
        plf plfVar;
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
                    plfVar = this;
                    context.registerReceiver(plfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    plfVar = this;
                    context.registerReceiver(plfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                plfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ri0 ri0Var, int i, nue nueVar, long j, boolean z) {
        x7e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            qi0 qi0Var = this.c;
            if (byteArray != null) {
                qob qobVar = (qob) qi0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = x7e.a;
                synchronized (x7e.class) {
                    int i3 = x7e.a;
                    ske skeVar = ske.c;
                    b = aae.b();
                    int i4 = x7e.a;
                }
                qobVar.w(ore.n(byteArray2, b), j, z);
                return;
            }
            ((qob) qi0Var.d).w(jtd.b(23, i, ri0Var, null, nueVar), j, z);
        } catch (Throwable unused) {
            hrd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.plf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
