package defpackage;

import android.util.FloatProperty;
public final class sq8 extends FloatProperty {
    public sq8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((it8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((it8) obj).b(f);
    }
}
