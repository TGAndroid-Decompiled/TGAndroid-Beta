package defpackage;

import java.util.ArrayList;
import java.util.Locale;
public final class br8 {
    public final rpc a;
    public int b;
    public long c;
    public long d;
    public long e;
    public zt8 f;
    public yt8 g;
    public int h;

    public br8(rpc rpcVar) {
        this.a = rpcVar;
    }

    public final void a() {
        zt8 zt8Var = this.f;
        if (zt8Var != null && this.g == null) {
            ArrayList arrayList = zt8Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yt8 yt8Var = (yt8) obj;
                String str = ((xt8) yt8Var.b.a.get(0)).d;
                int i2 = this.a.months;
                if (i2 == 12) {
                    if (str.equals("P1Y")) {
                        this.g = yt8Var;
                        return;
                    }
                } else {
                    Locale locale = Locale.ROOT;
                    if (str.equals("P" + i2 + "M")) {
                        this.g = yt8Var;
                        return;
                    }
                }
            }
        }
    }

    public final String b() {
        boolean b = n21.b();
        rpc rpcVar = this.a;
        if (!b && rpcVar.store_product != null) {
            if (this.f != null) {
                a();
                yt8 yt8Var = this.g;
                if (yt8Var == null) {
                    return "";
                }
                return ((xt8) yt8Var.b.a.get(0)).c;
            }
            return "";
        }
        return rpcVar.currency;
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
        if (!n21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            wj0.h();
            return wj0.f(b(), 6, g(), false);
        }
        return wj0.h().e(g(), b());
    }

    public final String e() {
        if (!n21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            wj0.h();
            return wj0.f(b(), 6, h(), false);
        }
        return wj0.h().e(h(), b());
    }

    public final String f() {
        if (!n21.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            wj0.h();
            return wj0.f(b(), 6, i(), false);
        }
        return wj0.h().e(i(), b());
    }

    public final long g() {
        boolean b = n21.b();
        rpc rpcVar = this.a;
        if (!b && rpcVar.store_product != null) {
            if (this.f != null) {
                a();
                yt8 yt8Var = this.g;
                if (yt8Var == null) {
                    return 0L;
                }
                return ((xt8) yt8Var.b.a.get(0)).b;
            }
            return 0L;
        }
        return rpcVar.amount;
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
