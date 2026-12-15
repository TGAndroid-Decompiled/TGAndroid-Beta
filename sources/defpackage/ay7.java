package defpackage;

import j$.util.Objects;
public final class ay7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public fy7 g;
    public int h;
    public boolean i;

    public static ay7 b(int i, String str, boolean z) {
        ?? naVar = new na(1, true);
        naVar.c = i;
        naVar.e = str;
        naVar.i = z;
        return naVar;
    }

    public static ay7 c(int i, String str, String str2) {
        ?? naVar = new na(5, true);
        naVar.c = i;
        naVar.e = str;
        naVar.f = str2;
        return naVar;
    }

    public static ay7 d(int i, String str) {
        ?? naVar = new na(4, true);
        naVar.c = i;
        naVar.e = str;
        return naVar;
    }

    @Override
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (ay7.class == naVar.getClass()) {
                ay7 ay7Var = (ay7) naVar;
                if (this.c == ay7Var.c && this.d == ay7Var.d && this.h == ay7Var.h && this.i == ay7Var.i && Objects.equals(this.e, ay7Var.e) && Objects.equals(this.f, ay7Var.f) && this.g == ay7Var.g) {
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
            if (obj != null && ay7.class == obj.getClass()) {
                ay7 ay7Var = (ay7) obj;
                if (this.c == ay7Var.c && this.h == ay7Var.h) {
                    if (this.a != 8) {
                        if (this.d == ay7Var.d && Objects.equals(this.e, ay7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, ay7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == ay7Var.g) {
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
