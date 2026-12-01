package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class gl7 extends kx5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public gl7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return kx5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final gl7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            gl7 gl7Var = (gl7) arrayList.get(i2);
            if (gl7Var.b == i) {
                return gl7Var;
            }
        }
        return null;
    }

    public final hl7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hl7 hl7Var = (hl7) arrayList.get(i2);
            if (hl7Var.b == i) {
                return hl7Var;
            }
        }
        return null;
    }
}
