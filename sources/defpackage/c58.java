package defpackage;

import j$.util.Objects;
public final class c58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public h58 g;
    public int h;
    public boolean i;

    public static c58 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static c58 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static c58 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (c58.class == naVar.getClass()) {
                c58 c58Var = (c58) naVar;
                if (this.c == c58Var.c && this.d == c58Var.d && this.h == c58Var.h && this.i == c58Var.i && Objects.equals(this.e, c58Var.e) && Objects.equals(this.f, c58Var.f) && this.g == c58Var.g) {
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
            if (obj != null && c58.class == obj.getClass()) {
                c58 c58Var = (c58) obj;
                if (this.c == c58Var.c && this.h == c58Var.h) {
                    if (this.a != 8) {
                        if (this.d == c58Var.d && Objects.equals(this.e, c58Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, c58Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == c58Var.g) {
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
