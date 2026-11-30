package defpackage;

import java.util.HashSet;
public final class uc1 {
    public static final uc1 b = new uc1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new uc1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public uc1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
