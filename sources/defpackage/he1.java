package defpackage;

import java.util.HashSet;
public final class he1 {
    public static final he1 b = new he1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new he1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public he1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
