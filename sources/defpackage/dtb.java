package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
public final class dtb extends BroadcastReceiver {
    public final byte a = 0;
    public Context b;
    public Object c;

    public dtb(hif hifVar) {
        this.c = hifVar;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        ts0 ts0Var = (ts0) this.c;
        if (ts0Var != null) {
            Context context = ((FirebaseMessaging) ts0Var.d).b;
            this.b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    public final synchronized void b() {
        Context context = this.b;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.b = null;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        String str = null;
        switch (this.a) {
            case 0:
                ts0 ts0Var = (ts0) this.c;
                if (ts0Var != null && ts0Var.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    ts0 ts0Var2 = (ts0) this.c;
                    Object obj = ts0Var2.d;
                    FirebaseMessaging.b(ts0Var2, 0L);
                    Context context2 = this.b;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.c = null;
                    return;
                }
                return;
            default:
                Uri data = intent.getData();
                if (data != null) {
                    str = data.getSchemeSpecificPart();
                }
                if ("com.google.android.gms".equals(str)) {
                    ((hif) this.c).a();
                    b();
                    return;
                }
                return;
        }
    }

    public dtb() {
    }
}
