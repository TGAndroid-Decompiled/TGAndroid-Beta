package defpackage;

import java.util.HashSet;
public final class fe1 {
    public static final fe1 b = new fe1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new fe1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public fe1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
