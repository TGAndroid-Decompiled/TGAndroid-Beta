package defpackage;

import j$.util.Objects;
public final class e81 extends ma {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public e81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static e81 b(int i, long j, String str, int i2) {
        e81 e81Var = new e81(11);
        e81Var.f = i;
        e81Var.d = str;
        e81Var.g = j;
        e81Var.h = i2;
        e81Var.j = false;
        return e81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e81.class == obj.getClass()) {
                e81 e81Var = (e81) obj;
                int i = this.a;
                if (i == e81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, e81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, e81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != e81Var.f || this.g != e81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != e81Var.c) {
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

    public e81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public e81(int i) {
        super(i, true);
        this.c = -1;
    }
}
