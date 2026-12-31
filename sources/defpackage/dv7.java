package defpackage;

import j$.util.Objects;
public final class dv7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public iv7 g;
    public int h;
    public boolean i;

    public static dv7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static dv7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static dv7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (dv7.class == naVar.getClass()) {
                dv7 dv7Var = (dv7) naVar;
                if (this.c == dv7Var.c && this.d == dv7Var.d && this.h == dv7Var.h && this.i == dv7Var.i && Objects.equals(this.e, dv7Var.e) && Objects.equals(this.f, dv7Var.f) && this.g == dv7Var.g) {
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
            if (obj != null && dv7.class == obj.getClass()) {
                dv7 dv7Var = (dv7) obj;
                if (this.c == dv7Var.c && this.h == dv7Var.h) {
                    if (this.a != 8) {
                        if (this.d == dv7Var.d && Objects.equals(this.e, dv7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, dv7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == dv7Var.g) {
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
