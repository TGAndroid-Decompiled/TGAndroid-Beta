package defpackage;

import android.util.FloatProperty;
public final class ed8 extends FloatProperty {
    public ed8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((uf8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((uf8) obj).b(f);
    }
}
