package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
public final class hob extends BroadcastReceiver {
    public final byte a = 0;
    public Context b;
    public Object c;

    public hob(icf icfVar) {
        this.c = icfVar;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        ss0 ss0Var = (ss0) this.c;
        if (ss0Var != null) {
            Context context = ((FirebaseMessaging) ss0Var.d).b;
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
                ss0 ss0Var = (ss0) this.c;
                if (ss0Var != null && ss0Var.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    ss0 ss0Var2 = (ss0) this.c;
                    Object obj = ss0Var2.d;
                    FirebaseMessaging.b(ss0Var2, 0L);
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
                    ((icf) this.c).a();
                    b();
                    return;
                }
                return;
        }
    }

    public hob() {
    }
}
