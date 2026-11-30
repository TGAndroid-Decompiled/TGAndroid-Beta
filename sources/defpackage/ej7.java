package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ej7 extends jv5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public ej7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return jv5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final ej7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ej7 ej7Var = (ej7) arrayList.get(i2);
            if (ej7Var.b == i) {
                return ej7Var;
            }
        }
        return null;
    }

    public final fj7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fj7 fj7Var = (fj7) arrayList.get(i2);
            if (fj7Var.b == i) {
                return fj7Var;
            }
        }
        return null;
    }
}
