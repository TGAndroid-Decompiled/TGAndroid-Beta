package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ho7 extends v06 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public ho7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return v06.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final ho7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ho7 ho7Var = (ho7) arrayList.get(i2);
            if (ho7Var.b == i) {
                return ho7Var;
            }
        }
        return null;
    }

    public final io7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            io7 io7Var = (io7) arrayList.get(i2);
            if (io7Var.b == i) {
                return io7Var;
            }
        }
        return null;
    }
}
