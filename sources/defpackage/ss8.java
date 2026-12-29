package defpackage;

import java.util.Arrays;
import java.util.Comparator;
public final class ss8 implements Comparator {
    public final at8 a;

    public ss8(at8 at8Var) {
        this.a = at8Var;
    }

    public final int a(zs8 zs8Var) {
        gmc gmcVar = this.a.r1;
        int size = gmcVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(gmcVar.answers.get(i).option, zs8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((zs8) obj);
        int a2 = a((zs8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
