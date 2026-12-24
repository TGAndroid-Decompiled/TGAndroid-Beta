package defpackage;

import android.util.FloatProperty;
public final class el8 extends FloatProperty {
    public el8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((wn8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wn8) obj).b(f);
    }
}
