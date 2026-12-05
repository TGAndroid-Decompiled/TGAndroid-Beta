package defpackage;

import android.util.FloatProperty;
public final class eh8 extends FloatProperty {
    public eh8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((uj8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((uj8) obj).b(f);
    }
}
