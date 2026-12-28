package defpackage;

import j$.util.Objects;
public final class n81 extends la {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public n81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static n81 b(int i, long j, String str, int i2) {
        n81 n81Var = new n81(11);
        n81Var.f = i;
        n81Var.d = str;
        n81Var.g = j;
        n81Var.h = i2;
        n81Var.j = false;
        return n81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && n81.class == obj.getClass()) {
                n81 n81Var = (n81) obj;
                int i = this.a;
                if (i == n81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, n81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, n81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != n81Var.f || this.g != n81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != n81Var.c) {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public n81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public n81(int i) {
        super(i, true);
        this.c = -1;
    }
}
