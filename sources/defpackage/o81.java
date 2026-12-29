package defpackage;

import j$.util.Objects;
public final class o81 extends la {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public o81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static o81 b(int i, long j, String str, int i2) {
        o81 o81Var = new o81(11);
        o81Var.f = i;
        o81Var.d = str;
        o81Var.g = j;
        o81Var.h = i2;
        o81Var.j = false;
        return o81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && o81.class == obj.getClass()) {
                o81 o81Var = (o81) obj;
                int i = this.a;
                if (i == o81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, o81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, o81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != o81Var.f || this.g != o81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != o81Var.c) {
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

    public o81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public o81(int i) {
        super(i, true);
        this.c = -1;
    }
}
