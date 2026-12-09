package defpackage;

import java.util.HashSet;
public final class ce1 {
    public static final ce1 b = new ce1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new ce1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public ce1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
