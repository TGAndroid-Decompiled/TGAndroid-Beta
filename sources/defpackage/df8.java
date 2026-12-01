package defpackage;

import android.util.FloatProperty;
public final class df8 extends FloatProperty {
    public df8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((th8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((th8) obj).b(f);
    }
}
