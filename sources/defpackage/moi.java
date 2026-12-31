package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class moi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final yj0 c;

    public moi(yj0 yj0Var, boolean z) {
        this.c = yj0Var;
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
        moi moiVar;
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
                    moiVar = this;
                    context.registerReceiver(moiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    moiVar = this;
                    context.registerReceiver(moiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                moiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, zj0 zj0Var, int i, mxh mxhVar, long j, boolean z) {
        zah b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            yj0 yj0Var = this.c;
            if (byteArray != null) {
                rpg rpgVar = (rpg) yj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = zah.a;
                synchronized (zah.class) {
                    int i3 = zah.a;
                    tnh tnhVar = tnh.c;
                    b = cdh.b();
                    int i4 = zah.a;
                }
                rpgVar.d(ouh.n(byteArray2, b), j, z);
                return;
            }
            ((rpg) yj0Var.d).d(nwg.b(23, i, zj0Var, null, mxhVar), j, z);
        } catch (Throwable unused) {
            mug.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moi.onReceive(android.content.Context, android.content.Intent):void");
    }
}
