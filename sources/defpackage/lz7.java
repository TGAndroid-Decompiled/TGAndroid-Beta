package defpackage;

import j$.util.Objects;
public final class lz7 extends la {
    public int c;
    public int d;
    public String e;
    public String f;
    public qz7 g;
    public int h;
    public boolean i;

    public static lz7 b(int i, String str, boolean z) {
        ?? laVar = new la(1, true);
        laVar.c = i;
        laVar.e = str;
        laVar.i = z;
        return laVar;
    }

    public static lz7 c(int i, String str, String str2) {
        ?? laVar = new la(5, true);
        laVar.c = i;
        laVar.e = str;
        laVar.f = str2;
        return laVar;
    }

    public static lz7 d(int i, String str) {
        ?? laVar = new la(4, true);
        laVar.c = i;
        laVar.e = str;
        return laVar;
    }

    @Override
    public final boolean a(la laVar) {
        if (this != laVar) {
            if (lz7.class == laVar.getClass()) {
                lz7 lz7Var = (lz7) laVar;
                if (this.c == lz7Var.c && this.d == lz7Var.d && this.h == lz7Var.h && this.i == lz7Var.i && Objects.equals(this.e, lz7Var.e) && Objects.equals(this.f, lz7Var.f) && this.g == lz7Var.g) {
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
            if (obj != null && lz7.class == obj.getClass()) {
                lz7 lz7Var = (lz7) obj;
                if (this.c == lz7Var.c && this.h == lz7Var.h) {
                    if (this.a != 8) {
                        if (this.d == lz7Var.d && Objects.equals(this.e, lz7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, lz7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == lz7Var.g) {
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
