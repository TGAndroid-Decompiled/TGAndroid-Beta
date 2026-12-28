package defpackage;

import java.util.Arrays;
import java.util.Comparator;
public final class ar8 implements Comparator {
    public final ir8 a;

    public ar8(ir8 ir8Var) {
        this.a = ir8Var;
    }

    public final int a(hr8 hr8Var) {
        ojc ojcVar = this.a.r1;
        int size = ojcVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(ojcVar.answers.get(i).option, hr8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((hr8) obj);
        int a2 = a((hr8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
