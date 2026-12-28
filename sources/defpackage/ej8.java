package defpackage;

import android.util.FloatProperty;
public final class ej8 extends FloatProperty {
    public ej8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((tl8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((tl8) obj).b(f);
    }
}
