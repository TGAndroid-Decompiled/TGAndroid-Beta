package defpackage;

import j$.util.Objects;
public final class ts7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public ys7 g;
    public int h;
    public boolean i;

    public static ts7 b(int i, String str, boolean z) {
        ?? kaVar = new ka(1, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.i = z;
        return kaVar;
    }

    public static ts7 c(int i, String str, String str2) {
        ?? kaVar = new ka(5, true);
        kaVar.c = i;
        kaVar.e = str;
        kaVar.f = str2;
        return kaVar;
    }

    public static ts7 d(int i, String str) {
        ?? kaVar = new ka(4, true);
        kaVar.c = i;
        kaVar.e = str;
        return kaVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (ts7.class == kaVar.getClass()) {
                ts7 ts7Var = (ts7) kaVar;
                if (this.c == ts7Var.c && this.d == ts7Var.d && this.h == ts7Var.h && this.i == ts7Var.i && Objects.equals(this.e, ts7Var.e) && Objects.equals(this.f, ts7Var.f) && this.g == ts7Var.g) {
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
            if (obj != null && ts7.class == obj.getClass()) {
                ts7 ts7Var = (ts7) obj;
                if (this.c == ts7Var.c && this.h == ts7Var.h) {
                    if (this.a != 8) {
                        if (this.d == ts7Var.d && Objects.equals(this.e, ts7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, ts7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == ts7Var.g) {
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
