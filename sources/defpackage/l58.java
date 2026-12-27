package defpackage;

import j$.util.Objects;
public final class l58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public q58 g;
    public int h;
    public boolean i;

    public static l58 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static l58 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static l58 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (l58.class == naVar.getClass()) {
                l58 l58Var = (l58) naVar;
                if (this.c == l58Var.c && this.d == l58Var.d && this.h == l58Var.h && this.i == l58Var.i && Objects.equals(this.e, l58Var.e) && Objects.equals(this.f, l58Var.f) && this.g == l58Var.g) {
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
            if (obj != null && l58.class == obj.getClass()) {
                l58 l58Var = (l58) obj;
                if (this.c == l58Var.c && this.h == l58Var.h) {
                    if (this.a != 8) {
                        if (this.d == l58Var.d && Objects.equals(this.e, l58Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, l58Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == l58Var.g) {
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
