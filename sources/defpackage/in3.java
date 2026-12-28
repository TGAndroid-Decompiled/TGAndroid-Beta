package defpackage;

import j$.util.Objects;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class in3 extends la {
    public final yxb c;
    public final flc d;
    public final rxb e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final w6d i;
    public final int j;
    public final int k;
    public final String l;
    public final tub m;
    public final qzc n;

    public in3(kn3 kn3Var, int i, yxb yxbVar) {
        super(i, true);
        char c;
        LongSparseIntArray longSparseIntArray = kn3Var.b0;
        boolean z = true;
        this.c = yxbVar;
        if (yxbVar != null) {
            int i2 = longSparseIntArray.get(yxbVar.id, -1);
            if (i2 >= 0) {
                this.k = i2;
            } else {
                int i3 = kn3Var.a0;
                kn3Var.a0 = i3 + 1;
                this.k = i3;
                longSparseIntArray.put(yxbVar.id, i3);
            }
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i4 = kn3Var.a0;
            kn3Var.a0 = i4 + 1;
            this.k = i4;
        }
        if (yxbVar != null) {
            int i5 = kn3Var.h;
            int i6 = kn3Var.J;
            if (i5 != 7 && i5 != 8) {
                this.g = yxbVar.pinned;
            } else {
                ni7[] ni7VarArr = gj7.w1(i6).Q;
                if (kn3Var.h == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ni7 ni7Var = ni7VarArr[c];
                this.g = (ni7Var == null || ni7Var.j.indexOfKey(yxbVar.id) < 0) ? false : z;
            }
            this.h = yxbVar.isFolder;
            this.f = gj7.w1(i6).z2(yxbVar.id);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.m, this.d, this.e, this.l);
    }

    public in3(kn3 kn3Var, String str) {
        super(22, false);
        HashMap hashMap = kn3Var.c0;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            this.k = num.intValue();
        } else {
            int i = kn3Var.a0;
            kn3Var.a0 = i + 1;
            this.k = i;
            hashMap.put(str, Integer.valueOf(i));
        }
        this.l = str;
    }

    public in3(kn3 kn3Var, qzc qzcVar) {
        super(23, false);
        this.n = qzcVar;
        long j = qzcVar.id;
        LongSparseIntArray longSparseIntArray = kn3Var.b0;
        int i = longSparseIntArray.get(j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = kn3Var.a0;
        kn3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(qzcVar.id, i2);
    }

    public in3(kn3 kn3Var, tub tubVar) {
        super(23, false);
        this.m = tubVar;
        long j = tubVar.id;
        LongSparseIntArray longSparseIntArray = kn3Var.b0;
        int i = longSparseIntArray.get(-j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = kn3Var.a0;
        kn3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(-tubVar.id, i2);
    }

    public in3(kn3 kn3Var, w6d w6dVar) {
        super(17, true);
        this.i = w6dVar;
        int i = kn3Var.a0;
        kn3Var.a0 = i + 1;
        this.k = i;
    }

    public in3(kn3 kn3Var, flc flcVar) {
        super(4, true);
        this.d = flcVar;
        int i = kn3Var.a0;
        kn3Var.a0 = i + 1;
        this.k = i;
    }

    public in3(kn3 kn3Var, int i) {
        super(i, true);
        this.j = i;
        if (i == 10) {
            this.k = 1;
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i2 = kn3Var.a0;
            kn3Var.a0 = i2 + 1;
            this.k = i2;
        }
    }

    public in3(kn3 kn3Var, int i, int i2) {
        super(5, true);
        this.j = i;
        int i3 = kn3Var.a0;
        kn3Var.a0 = i3 + 1;
        this.k = i3;
    }

    public in3(kn3 kn3Var, rxb rxbVar) {
        super(6, true);
        LongSparseIntArray longSparseIntArray = kn3Var.b0;
        this.e = rxbVar;
        if (rxbVar != null) {
            int i = longSparseIntArray.get(rxbVar.user_id, -1);
            if (i > 0) {
                this.k = i;
                return;
            }
            int i2 = kn3Var.a0;
            kn3Var.a0 = i2 + 1;
            this.k = i2;
            longSparseIntArray.put(rxbVar.user_id, i2);
            return;
        }
        int i3 = kn3Var.a0;
        kn3Var.a0 = i3 + 1;
        this.k = i3;
    }
}
