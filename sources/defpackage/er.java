package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class er {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static er c;
    public cv9 a;

    public static synchronized er a() {
        er erVar;
        synchronized (er.class) {
            if (c == null) {
                c();
            }
            erVar = c;
        }
        return erVar;
    }

    public static synchronized void c() {
        synchronized (er.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = cv9.d();
                c.a.l(new dr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
