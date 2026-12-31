package defpackage;

import j$.util.Objects;
public final class c81 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public c81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static c81 b(int i, long j, String str, int i2) {
        c81 c81Var = new c81(11);
        c81Var.f = i;
        c81Var.d = str;
        c81Var.g = j;
        c81Var.h = i2;
        c81Var.j = false;
        return c81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && c81.class == obj.getClass()) {
                c81 c81Var = (c81) obj;
                int i = this.a;
                if (i == c81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, c81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, c81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != c81Var.f || this.g != c81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != c81Var.c) {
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

    public c81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public c81(int i) {
        super(i, true);
        this.c = -1;
    }
}
