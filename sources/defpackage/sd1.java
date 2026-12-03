package defpackage;

import java.util.HashSet;
public final class sd1 {
    public static final sd1 b = new sd1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new sd1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public sd1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
