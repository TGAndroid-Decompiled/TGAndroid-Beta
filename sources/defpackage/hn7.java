package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class hn7 extends xz5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public hn7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return xz5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final hn7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hn7 hn7Var = (hn7) arrayList.get(i2);
            if (hn7Var.b == i) {
                return hn7Var;
            }
        }
        return null;
    }

    public final in7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            in7 in7Var = (in7) arrayList.get(i2);
            if (in7Var.b == i) {
                return in7Var;
            }
        }
        return null;
    }
}
