package defpackage;

import android.util.FloatProperty;
public final class hi8 extends FloatProperty {
    public hi8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((al8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((al8) obj).b(f);
    }
}
