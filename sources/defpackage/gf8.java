package defpackage;

import android.util.FloatProperty;
public final class gf8 extends FloatProperty {
    public gf8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((wh8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wh8) obj).b(f);
    }
}
