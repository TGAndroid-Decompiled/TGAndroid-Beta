package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class ep {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static ep c;
    public qi9 a;

    public static synchronized ep a() {
        ep epVar;
        synchronized (ep.class) {
            if (c == null) {
                c();
            }
            epVar = c;
        }
        return epVar;
    }

    public static synchronized void c() {
        synchronized (ep.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = qi9.d();
                c.a.l(new dp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
