package defpackage;

import java.util.HashSet;
public final class ie1 {
    public static final ie1 b = new ie1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new ie1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public ie1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
