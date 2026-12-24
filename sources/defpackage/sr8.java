package defpackage;

import android.util.FloatProperty;
public final class sr8 extends FloatProperty {
    public sr8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((iu8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((iu8) obj).b(f);
    }
}
