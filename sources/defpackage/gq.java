package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class gq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gq c;
    public qt9 a;

    public static synchronized gq a() {
        gq gqVar;
        synchronized (gq.class) {
            if (c == null) {
                c();
            }
            gqVar = c;
        }
        return gqVar;
    }

    public static synchronized void c() {
        synchronized (gq.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = qt9.d();
                c.a.l(new fq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
