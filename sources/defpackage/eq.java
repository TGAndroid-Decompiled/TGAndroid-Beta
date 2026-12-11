package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class eq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static eq c;
    public jl9 a;

    public static synchronized eq a() {
        eq eqVar;
        synchronized (eq.class) {
            if (c == null) {
                c();
            }
            eqVar = c;
        }
        return eqVar;
    }

    public static synchronized void c() {
        synchronized (eq.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = jl9.d();
                c.a.l(new dq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
