package defpackage;

import java.util.Comparator;
public final class dp0 implements Comparator {
    public final byte a;
    public final Comparator b;

    public dp0(Comparator comparator, byte b) {
        this.a = b;
        this.b = comparator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                return comparator.compare(((qjd) obj).default_name, ((qjd) obj2).default_name);
            case 1:
                return comparator.compare(((qjd) obj).default_name, ((qjd) obj2).default_name);
            default:
                return comparator.compare(((oy2) obj).a, ((oy2) obj2).a);
        }
    }
}
