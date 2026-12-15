package defpackage;

import android.util.FloatProperty;
public final class oj8 extends FloatProperty {
    public oj8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((gm8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((gm8) obj).b(f);
    }
}
