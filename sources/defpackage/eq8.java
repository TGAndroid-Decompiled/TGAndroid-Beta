package defpackage;

import android.util.FloatProperty;
public final class eq8 extends FloatProperty {
    public eq8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((vs8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((vs8) obj).b(f);
    }
}
