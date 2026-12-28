package defpackage;

import java.util.Comparator;
public final class kp0 implements Comparator {
    public final byte a;
    public final Comparator b;

    public kp0(Comparator comparator, byte b) {
        this.a = b;
        this.b = comparator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                return comparator.compare(((t8d) obj).default_name, ((t8d) obj2).default_name);
            case 1:
                return comparator.compare(((t8d) obj).default_name, ((t8d) obj2).default_name);
            default:
                return comparator.compare(((b03) obj).a, ((b03) obj2).a);
        }
    }
}
