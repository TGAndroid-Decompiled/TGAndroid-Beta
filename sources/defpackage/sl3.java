package defpackage;

import j$.util.Objects;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class sl3 extends na {
    public final qub c;
    public final arc d;
    public final jub e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final thd i;
    public final int j;
    public final int k;
    public final String l;
    public final iqb m;
    public final s8d n;

    public sl3(ul3 ul3Var, int i, qub qubVar) {
        super(i, true);
        char c;
        LongSparseIntArray longSparseIntArray = ul3Var.b0;
        boolean z = true;
        this.c = qubVar;
        if (qubVar != null) {
            int i2 = longSparseIntArray.get(qubVar.id, -1);
            if (i2 >= 0) {
                this.k = i2;
            } else {
                int i3 = ul3Var.a0;
                ul3Var.a0 = i3 + 1;
                this.k = i3;
                longSparseIntArray.put(qubVar.id, i3);
            }
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i4 = ul3Var.a0;
            ul3Var.a0 = i4 + 1;
            this.k = i4;
        }
        if (qubVar != null) {
            int i5 = ul3Var.h;
            int i6 = ul3Var.J;
            if (i5 != 7 && i5 != 8) {
                this.g = qubVar.pinned;
            } else {
                mf7[] mf7VarArr = gg7.w1(i6).Q;
                if (ul3Var.h == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                mf7 mf7Var = mf7VarArr[c];
                this.g = (mf7Var == null || mf7Var.j.indexOfKey(qubVar.id) < 0) ? false : z;
            }
            this.h = qubVar.isFolder;
            this.f = gg7.w1(i6).z2(qubVar.id);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.m, this.d, this.e, this.l);
    }

    public sl3(ul3 ul3Var, String str) {
        super(22, false);
        HashMap hashMap = ul3Var.c0;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            this.k = num.intValue();
        } else {
            int i = ul3Var.a0;
            ul3Var.a0 = i + 1;
            this.k = i;
            hashMap.put(str, Integer.valueOf(i));
        }
        this.l = str;
    }

    public sl3(ul3 ul3Var, s8d s8dVar) {
        super(23, false);
        this.n = s8dVar;
        long j = s8dVar.id;
        LongSparseIntArray longSparseIntArray = ul3Var.b0;
        int i = longSparseIntArray.get(j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ul3Var.a0;
        ul3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(s8dVar.id, i2);
    }

    public sl3(ul3 ul3Var, iqb iqbVar) {
        super(23, false);
        this.m = iqbVar;
        long j = iqbVar.id;
        LongSparseIntArray longSparseIntArray = ul3Var.b0;
        int i = longSparseIntArray.get(-j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ul3Var.a0;
        ul3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(-iqbVar.id, i2);
    }

    public sl3(ul3 ul3Var, thd thdVar) {
        super(17, true);
        this.i = thdVar;
        int i = ul3Var.a0;
        ul3Var.a0 = i + 1;
        this.k = i;
    }

    public sl3(ul3 ul3Var, arc arcVar) {
        super(4, true);
        this.d = arcVar;
        int i = ul3Var.a0;
        ul3Var.a0 = i + 1;
        this.k = i;
    }

    public sl3(ul3 ul3Var, int i) {
        super(i, true);
        this.j = i;
        if (i == 10) {
            this.k = 1;
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i2 = ul3Var.a0;
            ul3Var.a0 = i2 + 1;
            this.k = i2;
        }
    }

    public sl3(ul3 ul3Var, int i, int i2) {
        super(5, true);
        this.j = i;
        int i3 = ul3Var.a0;
        ul3Var.a0 = i3 + 1;
        this.k = i3;
    }

    public sl3(ul3 ul3Var, jub jubVar) {
        super(6, true);
        LongSparseIntArray longSparseIntArray = ul3Var.b0;
        this.e = jubVar;
        if (jubVar != null) {
            int i = longSparseIntArray.get(jubVar.user_id, -1);
            if (i > 0) {
                this.k = i;
                return;
            }
            int i2 = ul3Var.a0;
            ul3Var.a0 = i2 + 1;
            this.k = i2;
            longSparseIntArray.put(jubVar.user_id, i2);
            return;
        }
        int i3 = ul3Var.a0;
        ul3Var.a0 = i3 + 1;
        this.k = i3;
    }
}
