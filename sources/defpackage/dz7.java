package defpackage;

import j$.util.Objects;
public final class dz7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public iz7 g;
    public int h;
    public boolean i;

    public static dz7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static dz7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static dz7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (dz7.class == naVar.getClass()) {
                dz7 dz7Var = (dz7) naVar;
                if (this.c == dz7Var.c && this.d == dz7Var.d && this.h == dz7Var.h && this.i == dz7Var.i && Objects.equals(this.e, dz7Var.e) && Objects.equals(this.f, dz7Var.f) && this.g == dz7Var.g) {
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
            if (obj != null && dz7.class == obj.getClass()) {
                dz7 dz7Var = (dz7) obj;
                if (this.c == dz7Var.c && this.h == dz7Var.h) {
                    if (this.a != 8) {
                        if (this.d == dz7Var.d && Objects.equals(this.e, dz7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, dz7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == dz7Var.g) {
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
