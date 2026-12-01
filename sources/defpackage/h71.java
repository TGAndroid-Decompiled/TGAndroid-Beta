package defpackage;

import j$.util.Objects;
public final class h71 extends ja {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public h71(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static h71 b(int i, long j, String str, int i2) {
        h71 h71Var = new h71(11);
        h71Var.f = i;
        h71Var.d = str;
        h71Var.g = j;
        h71Var.h = i2;
        h71Var.j = false;
        return h71Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h71.class == obj.getClass()) {
                h71 h71Var = (h71) obj;
                int i = this.a;
                if (i == h71Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, h71Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, h71Var.e);
                        }
                        if (i == 11) {
                            if (this.f != h71Var.f || this.g != h71Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != h71Var.c) {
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

    public h71(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public h71(int i) {
        super(i, true);
        this.c = -1;
    }
}
