package defpackage;

import j$.util.Objects;
public final class ou7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public tu7 g;
    public int h;
    public boolean i;

    public static ou7 b(int i, String str, boolean z) {
        ?? kaVar = new ka(1, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.i = z;
        return kaVar;
    }

    public static ou7 c(int i, String str, String str2) {
        ?? kaVar = new ka(5, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.f = str2;
        return kaVar;
    }

    public static ou7 d(int i, String str) {
        ?? kaVar = new ka(4, true);
        kaVar.c = i;
        kaVar.e = str;
        return kaVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (ou7.class == kaVar.getClass()) {
                ou7 ou7Var = (ou7) kaVar;
                if (this.c == ou7Var.c && this.d == ou7Var.d && this.h == ou7Var.h && this.i == ou7Var.i && Objects.equals(this.e, ou7Var.e) && Objects.equals(this.f, ou7Var.f) && this.g == ou7Var.g) {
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
            if (obj != null && ou7.class == obj.getClass()) {
                ou7 ou7Var = (ou7) obj;
                if (this.c == ou7Var.c && this.h == ou7Var.h) {
                    if (this.a != 8) {
                        if (this.d == ou7Var.d && Objects.equals(this.e, ou7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, ou7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == ou7Var.g) {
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
