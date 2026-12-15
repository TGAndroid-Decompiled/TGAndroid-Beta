package defpackage;

import j$.util.Objects;
public final class ux7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public zx7 g;
    public int h;
    public boolean i;

    public static ux7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static ux7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static ux7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (ux7.class == naVar.getClass()) {
                ux7 ux7Var = (ux7) naVar;
                if (this.c == ux7Var.c && this.d == ux7Var.d && this.h == ux7Var.h && this.i == ux7Var.i && Objects.equals(this.e, ux7Var.e) && Objects.equals(this.f, ux7Var.f) && this.g == ux7Var.g) {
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
            if (obj != null && ux7.class == obj.getClass()) {
                ux7 ux7Var = (ux7) obj;
                if (this.c == ux7Var.c && this.h == ux7Var.h) {
                    if (this.a != 8) {
                        if (this.d == ux7Var.d && Objects.equals(this.e, ux7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, ux7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == ux7Var.g) {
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
