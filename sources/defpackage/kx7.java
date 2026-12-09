package defpackage;

import j$.util.Objects;
public final class kx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public px7 g;
    public int h;
    public boolean i;

    public static kx7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static kx7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static kx7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (kx7.class == naVar.getClass()) {
                kx7 kx7Var = (kx7) naVar;
                if (this.c == kx7Var.c && this.d == kx7Var.d && this.h == kx7Var.h && this.i == kx7Var.i && Objects.equals(this.e, kx7Var.e) && Objects.equals(this.f, kx7Var.f) && this.g == kx7Var.g) {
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
            if (obj != null && kx7.class == obj.getClass()) {
                kx7 kx7Var = (kx7) obj;
                if (this.c == kx7Var.c && this.h == kx7Var.h) {
                    if (this.a != 8) {
                        if (this.d == kx7Var.d && Objects.equals(this.e, kx7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, kx7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == kx7Var.g) {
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
