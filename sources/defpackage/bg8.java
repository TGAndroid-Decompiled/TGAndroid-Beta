package defpackage;

import android.util.FloatProperty;
public final class bg8 extends FloatProperty {
    public bg8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((qi8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((qi8) obj).b(f);
    }
}
