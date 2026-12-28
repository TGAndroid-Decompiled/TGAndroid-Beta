package defpackage;

import j$.util.Objects;
public final class fy7 extends la {
    public int c;
    public int d;
    public String e;
    public String f;
    public ky7 g;
    public int h;
    public boolean i;

    public static fy7 b(int i, String str, boolean z) {
        ?? laVar = new la(1, true);
        laVar.c = i;
        laVar.e = str;
        laVar.i = z;
        return laVar;
    }

    public static fy7 c(int i, String str, String str2) {
        ?? laVar = new la(5, true);
        laVar.c = i;
        laVar.e = str;
        laVar.f = str2;
        return laVar;
    }

    public static fy7 d(int i, String str) {
        ?? laVar = new la(4, true);
        laVar.c = i;
        laVar.e = str;
        return laVar;
    }

    @Override
    public final boolean a(la laVar) {
        if (this != laVar) {
            if (fy7.class == laVar.getClass()) {
                fy7 fy7Var = (fy7) laVar;
                if (this.c == fy7Var.c && this.d == fy7Var.d && this.h == fy7Var.h && this.i == fy7Var.i && Objects.equals(this.e, fy7Var.e) && Objects.equals(this.f, fy7Var.f) && this.g == fy7Var.g) {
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
            if (obj != null && fy7.class == obj.getClass()) {
                fy7 fy7Var = (fy7) obj;
                if (this.c == fy7Var.c && this.h == fy7Var.h) {
                    if (this.a != 8) {
                        if (this.d == fy7Var.d && Objects.equals(this.e, fy7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, fy7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == fy7Var.g) {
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
