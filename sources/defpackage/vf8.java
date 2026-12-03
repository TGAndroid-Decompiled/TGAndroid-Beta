package defpackage;

import android.util.FloatProperty;
public final class vf8 extends FloatProperty {
    public vf8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((mi8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((mi8) obj).b(f);
    }
}
