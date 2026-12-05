package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ll4 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public ll4(Context context) {
        this.a = context;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        synchronized (ml4.k) {
            Iterator it = ((ws) ml4.l.values()).iterator();
            while (it.hasNext()) {
                ((ml4) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
