package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class gr {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gr c;
    public hv9 a;

    public static synchronized gr a() {
        gr grVar;
        synchronized (gr.class) {
            if (c == null) {
                c();
            }
            grVar = c;
        }
        return grVar;
    }

    public static synchronized void c() {
        synchronized (gr.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = hv9.d();
                c.a.l(new fr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
