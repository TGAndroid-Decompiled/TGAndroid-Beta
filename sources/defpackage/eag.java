package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;
public final class eag implements oq4 {
    public final Context a;

    public eag(Context context) {
        this.a = context;
    }

    @Override
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override
    public final void b() {
        Utilities.e.b(new ch1(this.a, (byte) 29));
    }
}
