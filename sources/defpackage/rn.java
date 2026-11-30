package defpackage;

import android.util.Property;
public abstract class rn extends Property {
    public final byte a;

    public rn(String str, byte b) {
        super(Float.class, str);
        this.a = b;
        switch (b) {
            case 1:
                super(Integer.class, str);
                return;
            default:
                return;
        }
    }

    public abstract void a(int i, Object obj);

    public abstract void b(Object obj, float f);

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                b(obj, ((Float) obj2).floatValue());
                return;
            default:
                a(((Integer) obj2).intValue(), obj);
                return;
        }
    }
}
