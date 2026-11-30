package defpackage;

import android.util.FloatProperty;
public final class uc8 extends FloatProperty {
    public uc8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((kf8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((kf8) obj).b(f);
    }
}
