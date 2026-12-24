package defpackage;

import j$.util.Objects;
public final class q58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public v58 g;
    public int h;
    public boolean i;

    public static q58 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static q58 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static q58 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (q58.class == naVar.getClass()) {
                q58 q58Var = (q58) naVar;
                if (this.c == q58Var.c && this.d == q58Var.d && this.h == q58Var.h && this.i == q58Var.i && Objects.equals(this.e, q58Var.e) && Objects.equals(this.f, q58Var.f) && this.g == q58Var.g) {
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
            if (obj != null && q58.class == obj.getClass()) {
                q58 q58Var = (q58) obj;
                if (this.c == q58Var.c && this.h == q58Var.h) {
                    if (this.a != 8) {
                        if (this.d == q58Var.d && Objects.equals(this.e, q58Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, q58Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == q58Var.g) {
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
