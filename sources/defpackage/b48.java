package defpackage;

import j$.util.Objects;
public final class b48 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public g48 g;
    public int h;
    public boolean i;

    public static b48 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static b48 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static b48 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (b48.class == naVar.getClass()) {
                b48 b48Var = (b48) naVar;
                if (this.c == b48Var.c && this.d == b48Var.d && this.h == b48Var.h && this.i == b48Var.i && Objects.equals(this.e, b48Var.e) && Objects.equals(this.f, b48Var.f) && this.g == b48Var.g) {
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
            if (obj != null && b48.class == obj.getClass()) {
                b48 b48Var = (b48) obj;
                if (this.c == b48Var.c && this.h == b48Var.h) {
                    if (this.a != 8) {
                        if (this.d == b48Var.d && Objects.equals(this.e, b48Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, b48Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == b48Var.g) {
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
