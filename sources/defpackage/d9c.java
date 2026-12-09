package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.TimeUnit;
public final class d9c extends BroadcastReceiver {
    public e9c a;
    public final e9c b;

    public d9c(e9c e9cVar, e9c e9cVar2) {
        this.b = e9cVar;
        this.a = e9cVar2;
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
        e9c e9cVar = this.a;
        if (e9cVar == null) {
            return;
        }
        if (!e9cVar.d()) {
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
        e9c e9cVar2 = this.a;
        e9cVar2.d.e.schedule(e9cVar2, 0L, TimeUnit.SECONDS);
        context.unregisterReceiver(this);
        this.a = null;
    }
}
