package defpackage;

import java.util.HashSet;
public final class uf1 {
    public static final uf1 b = new uf1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new uf1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public uf1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
