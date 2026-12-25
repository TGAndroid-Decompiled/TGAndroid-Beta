package defpackage;

import java.util.Arrays;
public abstract class nac {
    public static final long b = ez.a.objectFieldOffset(nac.class.getDeclaredField("_size$volatile"));
    private volatile int _size$volatile;
    public cc4[] a;

    public final void a(cc4 cc4Var) {
        cc4Var.d((dc4) this);
        cc4[] cc4VarArr = this.a;
        if (cc4VarArr == null) {
            cc4VarArr = new cc4[4];
            this.a = cc4VarArr;
        } else if (b() >= cc4VarArr.length) {
            cc4VarArr = (cc4[]) Arrays.copyOf(cc4VarArr, b() << 1);
            this.a = cc4VarArr;
        }
        int b2 = b();
        ez.a.putIntVolatile(this, b, b2 + 1);
        cc4VarArr[b2] = cc4Var;
        cc4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ez.a.getIntVolatile(this, b);
    }

    public final void c(cc4 cc4Var) {
        synchronized (this) {
            if (cc4Var.b() != null) {
                d(cc4Var.b);
            }
        }
    }

    public final defpackage.cc4 d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nac.d(int):cc4");
    }

    public final void e(int i) {
        while (i > 0) {
            cc4[] cc4VarArr = this.a;
            cc4VarArr.getClass();
            int i2 = (i - 1) / 2;
            cc4 cc4Var = cc4VarArr[i2];
            cc4Var.getClass();
            cc4 cc4Var2 = cc4VarArr[i];
            cc4Var2.getClass();
            if (cc4Var.compareTo(cc4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        cc4[] cc4VarArr = this.a;
        cc4VarArr.getClass();
        cc4 cc4Var = cc4VarArr[i2];
        cc4Var.getClass();
        cc4 cc4Var2 = cc4VarArr[i];
        cc4Var2.getClass();
        cc4VarArr[i] = cc4Var;
        cc4VarArr[i2] = cc4Var2;
        cc4Var.b = i;
        cc4Var2.b = i2;
    }
}
