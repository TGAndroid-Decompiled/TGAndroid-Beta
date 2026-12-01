package defpackage;

import android.util.FloatProperty;
public final class hf8 extends FloatProperty {
    public hf8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((xh8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((xh8) obj).b(f);
    }
}
