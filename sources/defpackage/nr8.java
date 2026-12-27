package defpackage;

import android.util.FloatProperty;
public final class nr8 extends FloatProperty {
    public nr8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((eu8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((eu8) obj).b(f);
    }
}
