package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.TimeUnit;
public final class p4c extends BroadcastReceiver {
    public q4c a;
    public final q4c b;

    public p4c(q4c q4cVar, q4c q4cVar2) {
        this.b = q4cVar;
        this.a = q4cVar2;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        this.b.a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override
    public final synchronized void onReceive(Context context, Intent intent) {
        boolean z;
        q4c q4cVar = this.a;
        if (q4cVar == null) {
            return;
        }
        if (!q4cVar.d()) {
            return;
        }
        if (!Log.isLoggable("FirebaseMessaging", 3) && (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
        }
        q4c q4cVar2 = this.a;
        q4cVar2.d.e.schedule(q4cVar2, 0L, TimeUnit.SECONDS);
        context.unregisterReceiver(this);
        this.a = null;
    }
}
