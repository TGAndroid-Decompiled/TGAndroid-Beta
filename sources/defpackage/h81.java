package defpackage;

import j$.util.Objects;
public final class h81 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public h81(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static h81 b(int i, long j, String str, int i2) {
        h81 h81Var = new h81(11);
        h81Var.f = i;
        h81Var.d = str;
        h81Var.g = j;
        h81Var.h = i2;
        h81Var.j = false;
        return h81Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h81.class == obj.getClass()) {
                h81 h81Var = (h81) obj;
                int i = this.a;
                if (i == h81Var.a) {
                    if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                        if (i == 3) {
                            return Objects.equals(this.d, h81Var.d);
                        }
                        if (i == 1) {
                            return Objects.equals(this.e, h81Var.e);
                        }
                        if (i == 11) {
                            if (this.f != h81Var.f || this.g != h81Var.g) {
                                return false;
                            }
                        } else if (i != 7 || this.c != h81Var.c) {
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

    public h81(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public h81(int i) {
        super(i, true);
        this.c = -1;
    }
}
