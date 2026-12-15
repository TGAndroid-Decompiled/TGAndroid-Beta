package defpackage;

import android.util.FloatProperty;
public final class ij8 extends FloatProperty {
    public ij8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((am8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((am8) obj).b(f);
    }
}
