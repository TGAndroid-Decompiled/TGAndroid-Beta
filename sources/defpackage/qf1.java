package defpackage;

import java.util.HashSet;
public final class qf1 {
    public static final qf1 b = new qf1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new qf1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public qf1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
