package defpackage;

import java.util.HashSet;
public final class tc1 {
    public static final tc1 b = new tc1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new tc1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public tc1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
