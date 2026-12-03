package defpackage;

import j$.util.Objects;
public final class nu7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public su7 g;
    public int h;
    public boolean i;

    public static nu7 b(int i, String str, boolean z) {
        ?? kaVar = new ka(1, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.i = z;
        return kaVar;
    }

    public static nu7 c(int i, String str, String str2) {
        ?? kaVar = new ka(5, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.f = str2;
        return kaVar;
    }

    public static nu7 d(int i, String str) {
        ?? kaVar = new ka(4, true);
        kaVar.c = i;
        kaVar.e = str;
        return kaVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (nu7.class == kaVar.getClass()) {
                nu7 nu7Var = (nu7) kaVar;
                if (this.c == nu7Var.c && this.d == nu7Var.d && this.h == nu7Var.h && this.i == nu7Var.i && Objects.equals(this.e, nu7Var.e) && Objects.equals(this.f, nu7Var.f) && this.g == nu7Var.g) {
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
            if (obj != null && nu7.class == obj.getClass()) {
                nu7 nu7Var = (nu7) obj;
                if (this.c == nu7Var.c && this.h == nu7Var.h) {
                    if (this.a != 8) {
                        if (this.d == nu7Var.d && Objects.equals(this.e, nu7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, nu7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == nu7Var.g) {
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
