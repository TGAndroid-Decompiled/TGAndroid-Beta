package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class cpf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final oj0 c;

    public cpf(oj0 oj0Var, boolean z) {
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
        cpf cpfVar;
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
                    cpfVar = this;
                    context.registerReceiver(cpfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    cpfVar = this;
                    context.registerReceiver(cpfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                cpfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, pj0 pj0Var, int i, yxe yxeVar, long j, boolean z) {
        jbe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            oj0 oj0Var = this.c;
            if (byteArray != null) {
                vec vecVar = (vec) oj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = jbe.a;
                synchronized (jbe.class) {
                    int i3 = jbe.a;
                    eoe eoeVar = eoe.c;
                    b = mde.b();
                    int i4 = jbe.a;
                }
                vecVar.B(ave.n(byteArray2, b), j, z);
                return;
            }
            ((vec) oj0Var.d).B(vwd.b(23, i, pj0Var, null, yxeVar), j, z);
        } catch (Throwable unused) {
            tud.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cpf.onReceive(android.content.Context, android.content.Intent):void");
    }
}
