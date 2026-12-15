package defpackage;

import android.util.FloatProperty;
public final class lj8 extends FloatProperty {
    public lj8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((dm8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((dm8) obj).b(f);
    }
}
