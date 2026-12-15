package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class eo7 extends t06 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public eo7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return t06.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final eo7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            eo7 eo7Var = (eo7) arrayList.get(i2);
            if (eo7Var.b == i) {
                return eo7Var;
            }
        }
        return null;
    }

    public final fo7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fo7 fo7Var = (fo7) arrayList.get(i2);
            if (fo7Var.b == i) {
                return fo7Var;
            }
        }
        return null;
    }
}
