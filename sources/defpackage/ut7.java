package defpackage;

import j$.util.Objects;
public final class ut7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public zt7 g;
    public int h;
    public boolean i;

    public static ut7 b(int i, String str, boolean z) {
        ?? jaVar = new ja(1, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.i = z;
        return jaVar;
    }

    public static ut7 c(int i, String str, String str2) {
        ?? jaVar = new ja(5, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.f = str2;
        return jaVar;
    }

    public static ut7 d(int i, String str) {
        ?? jaVar = new ja(4, true);
        jaVar.c = i;
        jaVar.e = str;
        return jaVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (ut7.class == jaVar.getClass()) {
                ut7 ut7Var = (ut7) jaVar;
                if (this.c == ut7Var.c && this.d == ut7Var.d && this.h == ut7Var.h && this.i == ut7Var.i && Objects.equals(this.e, ut7Var.e) && Objects.equals(this.f, ut7Var.f) && this.g == ut7Var.g) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ut7.class == obj.getClass()) {
                ut7 ut7Var = (ut7) obj;
                if (this.c == ut7Var.c && this.h == ut7Var.h) {
                    if (this.a != 8) {
                        if (this.d == ut7Var.d && Objects.equals(this.e, ut7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, ut7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == ut7Var.g) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
