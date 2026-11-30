package defpackage;

import android.util.FloatProperty;
public final class ce8 extends FloatProperty {
    public ce8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((sg8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((sg8) obj).b(f);
    }
}
