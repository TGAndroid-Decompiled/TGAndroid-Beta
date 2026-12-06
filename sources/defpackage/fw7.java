package defpackage;

import j$.util.Objects;
public final class fw7 extends ma {
    public int c;
    public int d;
    public String e;
    public String f;
    public kw7 g;
    public int h;
    public boolean i;

    public static fw7 b(int i, String str, boolean z) {
        ?? maVar = new ma(1, true);
        maVar.c = i;
        maVar.e = str;
        maVar.i = z;
        return maVar;
    }

    public static fw7 c(int i, String str, String str2) {
        ?? maVar = new ma(5, true);
        maVar.c = i;
        maVar.e = str;
        maVar.f = str2;
        return maVar;
    }

    public static fw7 d(int i, String str) {
        ?? maVar = new ma(4, true);
        maVar.c = i;
        maVar.e = str;
        return maVar;
    }

    @Override
    public final boolean a(ma maVar) {
        if (this != maVar) {
            if (fw7.class == maVar.getClass()) {
                fw7 fw7Var = (fw7) maVar;
                if (this.c == fw7Var.c && this.d == fw7Var.d && this.h == fw7Var.h && this.i == fw7Var.i && Objects.equals(this.e, fw7Var.e) && Objects.equals(this.f, fw7Var.f) && this.g == fw7Var.g) {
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
            if (obj != null && fw7.class == obj.getClass()) {
                fw7 fw7Var = (fw7) obj;
                if (this.c == fw7Var.c && this.h == fw7Var.h) {
                    if (this.a != 8) {
                        if (this.d == fw7Var.d && Objects.equals(this.e, fw7Var.e)) {
                            if (this.a != 6 && !Objects.equals(this.f, fw7Var.f)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (this.g == fw7Var.g) {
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
