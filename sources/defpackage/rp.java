package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
public final class rp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rp c;
    public gj9 a;

    public static synchronized rp a() {
        rp rpVar;
        synchronized (rp.class) {
            if (c == null) {
                c();
            }
            rpVar = c;
        }
        return rpVar;
    }

    public static synchronized void c() {
        synchronized (rp.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = gj9.d();
                c.a.l(new qp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
