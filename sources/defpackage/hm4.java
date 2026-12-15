package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class hm4 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public hm4(Context context) {
        this.a = context;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        synchronized (im4.k) {
            Iterator it = ((jt) im4.l.values()).iterator();
            while (it.hasNext()) {
                ((im4) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
