package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class fm4 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public fm4(Context context) {
        this.a = context;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        synchronized (gm4.k) {
            Iterator it = ((jt) gm4.l.values()).iterator();
            while (it.hasNext()) {
                ((gm4) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
