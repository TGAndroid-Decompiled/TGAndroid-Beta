package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class qk4 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public qk4(Context context) {
        this.a = context;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        synchronized (rk4.k) {
            Iterator it = ((vt) rk4.l.values()).iterator();
            while (it.hasNext()) {
                ((rk4) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
