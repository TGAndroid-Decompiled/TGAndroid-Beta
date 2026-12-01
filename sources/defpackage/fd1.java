package defpackage;

import java.util.HashSet;
public final class fd1 {
    public static final fd1 b = new fd1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new fd1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public fd1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
