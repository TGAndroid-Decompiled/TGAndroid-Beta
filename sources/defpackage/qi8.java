package defpackage;

import android.util.FloatProperty;
public final class qi8 extends FloatProperty {
    public qi8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((jl8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((jl8) obj).b(f);
    }
}
