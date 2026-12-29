package defpackage;

import j$.util.Objects;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class jn3 extends la {
    public final g0c c;
    public final xnc d;
    public final zzb e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final q9d i;
    public final int j;
    public final int k;
    public final String l;
    public final bxb m;
    public final k2d n;

    public jn3(ln3 ln3Var, int i, g0c g0cVar) {
        super(i, true);
        char c;
        LongSparseIntArray longSparseIntArray = ln3Var.b0;
        boolean z = true;
        this.c = g0cVar;
        if (g0cVar != null) {
            int i2 = longSparseIntArray.get(g0cVar.id, -1);
            if (i2 >= 0) {
                this.k = i2;
            } else {
                int i3 = ln3Var.a0;
                ln3Var.a0 = i3 + 1;
                this.k = i3;
                longSparseIntArray.put(g0cVar.id, i3);
            }
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i4 = ln3Var.a0;
            ln3Var.a0 = i4 + 1;
            this.k = i4;
        }
        if (g0cVar != null) {
            int i5 = ln3Var.h;
            int i6 = ln3Var.J;
            if (i5 != 7 && i5 != 8) {
                this.g = g0cVar.pinned;
            } else {
                sj7[] sj7VarArr = mk7.w1(i6).Q;
                if (ln3Var.h == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                sj7 sj7Var = sj7VarArr[c];
                this.g = (sj7Var == null || sj7Var.j.indexOfKey(g0cVar.id) < 0) ? false : z;
            }
            this.h = g0cVar.isFolder;
            this.f = mk7.w1(i6).z2(g0cVar.id);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.m, this.d, this.e, this.l);
    }

    public jn3(ln3 ln3Var, String str) {
        super(22, false);
        HashMap hashMap = ln3Var.c0;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            this.k = num.intValue();
        } else {
            int i = ln3Var.a0;
            ln3Var.a0 = i + 1;
            this.k = i;
            hashMap.put(str, Integer.valueOf(i));
        }
        this.l = str;
    }

    public jn3(ln3 ln3Var, k2d k2dVar) {
        super(23, false);
        this.n = k2dVar;
        long j = k2dVar.id;
        LongSparseIntArray longSparseIntArray = ln3Var.b0;
        int i = longSparseIntArray.get(j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ln3Var.a0;
        ln3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(k2dVar.id, i2);
    }

    public jn3(ln3 ln3Var, bxb bxbVar) {
        super(23, false);
        this.m = bxbVar;
        long j = bxbVar.id;
        LongSparseIntArray longSparseIntArray = ln3Var.b0;
        int i = longSparseIntArray.get(-j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ln3Var.a0;
        ln3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(-bxbVar.id, i2);
    }

    public jn3(ln3 ln3Var, q9d q9dVar) {
        super(17, true);
        this.i = q9dVar;
        int i = ln3Var.a0;
        ln3Var.a0 = i + 1;
        this.k = i;
    }

    public jn3(ln3 ln3Var, xnc xncVar) {
        super(4, true);
        this.d = xncVar;
        int i = ln3Var.a0;
        ln3Var.a0 = i + 1;
        this.k = i;
    }

    public jn3(ln3 ln3Var, int i) {
        super(i, true);
        this.j = i;
        if (i == 10) {
            this.k = 1;
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i2 = ln3Var.a0;
            ln3Var.a0 = i2 + 1;
            this.k = i2;
        }
    }

    public jn3(ln3 ln3Var, int i, int i2) {
        super(5, true);
        this.j = i;
        int i3 = ln3Var.a0;
        ln3Var.a0 = i3 + 1;
        this.k = i3;
    }

    public jn3(ln3 ln3Var, zzb zzbVar) {
        super(6, true);
        LongSparseIntArray longSparseIntArray = ln3Var.b0;
        this.e = zzbVar;
        if (zzbVar != null) {
            int i = longSparseIntArray.get(zzbVar.user_id, -1);
            if (i > 0) {
                this.k = i;
                return;
            }
            int i2 = ln3Var.a0;
            ln3Var.a0 = i2 + 1;
            this.k = i2;
            longSparseIntArray.put(zzbVar.user_id, i2);
            return;
        }
        int i3 = ln3Var.a0;
        ln3Var.a0 = i3 + 1;
        this.k = i3;
    }
}
