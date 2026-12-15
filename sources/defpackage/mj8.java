package defpackage;

import android.util.FloatProperty;
public final class mj8 extends FloatProperty {
    public mj8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((em8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((em8) obj).b(f);
    }
}
