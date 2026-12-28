package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class rq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rq c;
    public wl9 a;

    public static synchronized rq a() {
        rq rqVar;
        synchronized (rq.class) {
            if (c == null) {
                c();
            }
            rqVar = c;
        }
        return rqVar;
    }

    public static synchronized void c() {
        synchronized (rq.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = wl9.d();
                c.a.l(new qq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
