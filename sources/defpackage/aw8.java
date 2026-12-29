package defpackage;

import java.util.ArrayList;
import java.util.Locale;
public final class aw8 {
    public final vmc a;
    public int b;
    public long c;
    public long d;
    public long e;
    public zy8 f;
    public yy8 g;
    public int h;

    public aw8(vmc vmcVar) {
        this.a = vmcVar;
    }

    public final void a() {
        zy8 zy8Var = this.f;
        if (zy8Var != null && this.g == null) {
            ArrayList arrayList = zy8Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yy8 yy8Var = (yy8) obj;
                String str = ((xy8) yy8Var.b.a.get(0)).d;
                int i2 = this.a.months;
                if (i2 == 12) {
                    if (str.equals("P1Y")) {
                        this.g = yy8Var;
                        return;
                    }
                } else {
                    Locale locale = Locale.ROOT;
                    if (str.equals("P" + i2 + "M")) {
                        this.g = yy8Var;
                        return;
                    }
                }
            }
        }
    }

    public final String b() {
        boolean b = z21.b();
        vmc vmcVar = this.a;
        if (!b && vmcVar.store_product != null) {
            if (this.f != null) {
                a();
                yy8 yy8Var = this.g;
                if (yy8Var == null) {
                    return "";
                }
                return ((xy8) yy8Var.b.a.get(0)).c;
            }
            return "";
        }
        return vmcVar.currency;
    }

    public final int c() {
        if (this.b == 0) {
            if (h() == 0) {
                return 0;
            }
            if (this.e != 0) {
                int i = (int) ((1.0d - (i() / this.e)) * 100.0d);
                this.b = i;
                if (i == 0) {
                    this.b = -1;
                }
            }
        }
        return this.b;
    }

    public final String d() {
        if (!z21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            ck0.h();
            return ck0.f(b(), 6, g(), false);
        }
        return ck0.h().e(g(), b());
    }

    public final String e() {
        if (!z21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            ck0.h();
            return ck0.f(b(), 6, h(), false);
        }
        return ck0.h().e(h(), b());
    }

    public final String f() {
        if (!z21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            ck0.h();
            return ck0.f(b(), 6, i(), false);
        }
        return ck0.h().e(i(), b());
    }

    public final long g() {
        boolean b = z21.b();
        vmc vmcVar = this.a;
        if (!b && vmcVar.store_product != null) {
            if (this.f != null) {
                a();
                yy8 yy8Var = this.g;
                if (yy8Var == null) {
                    return 0L;
                }
                return ((xy8) yy8Var.b.a.get(0)).b;
            }
            return 0L;
        }
        return vmcVar.amount;
    }

    public final long h() {
        if (this.c == 0) {
            long g = g();
            if (g != 0) {
                this.c = g / this.a.months;
            }
        }
        return this.c;
    }

    public final long i() {
        if (this.d == 0) {
            long g = g();
            if (g != 0) {
                this.d = (long) ((g / this.a.months) * 12.0d);
            }
        }
        return this.d;
    }
}
