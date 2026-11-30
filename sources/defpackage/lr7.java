package defpackage;

import j$.util.Objects;
public final class lr7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public qr7 g;
    public int h;
    public boolean i;

    public static lr7 b(int i, String str, boolean z) {
        ?? jaVar = new ja(1, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.i = z;
        return jaVar;
    }

    public static lr7 c(int i, String str, String str2) {
        ?? jaVar = new ja(5, true);
        jaVar.c = i;
        jaVar.e = str;
        jaVar.f = str2;
        return jaVar;
    }

    public static lr7 d(int i, String str) {
        ?? jaVar = new ja(4, true);
        jaVar.c = i;
        jaVar.e = str;
        return jaVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (lr7.class == jaVar.getClass()) {
                lr7 lr7Var = (lr7) jaVar;
                if (this.c == lr7Var.c && this.d == lr7Var.d && this.h == lr7Var.h && this.i == lr7Var.i && Objects.equals(this.e, lr7Var.e) && Objects.equals(this.f, lr7Var.f) && this.g == lr7Var.g) {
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
            if (obj != null && lr7.class == obj.getClass()) {
                lr7 lr7Var = (lr7) obj;
                if (this.c == lr7Var.c && this.h == lr7Var.h) {
                    if (this.a != 8) {
                        if (this.d == lr7Var.d && Objects.equals(this.e, lr7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, lr7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == lr7Var.g) {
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
