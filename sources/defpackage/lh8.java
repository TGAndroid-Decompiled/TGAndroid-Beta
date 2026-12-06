package defpackage;

import android.util.FloatProperty;
public final class lh8 extends FloatProperty {
    public lh8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((ck8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ck8) obj).b(f);
    }
}
