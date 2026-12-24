package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class gr4 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public gr4(Context context) {
        this.a = context;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        synchronized (hr4.k) {
            Iterator it = ((ku) hr4.l.values()).iterator();
            while (it.hasNext()) {
                ((hr4) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
