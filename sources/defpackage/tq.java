package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class tq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static tq c;
    public ci9 a;

    public static synchronized tq a() {
        tq tqVar;
        synchronized (tq.class) {
            if (c == null) {
                c();
            }
            tqVar = c;
        }
        return tqVar;
    }

    public static synchronized void c() {
        synchronized (tq.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = ci9.d();
                c.a.l(new sq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
