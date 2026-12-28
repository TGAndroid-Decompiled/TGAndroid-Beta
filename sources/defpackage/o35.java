package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o35 {
    public final TLRPC.TL_premiumGiftOption a;
    public final ckc b;
    public final ckc c;
    public int d;
    public long e;
    public long f;
    public ix8 g;

    public o35(ckc ckcVar, ckc ckcVar2) {
        this.a = null;
        this.b = ckcVar;
        this.c = vs8.B(ckcVar2) ? ckcVar2 : null;
    }

    public final String a() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            if (y21.b() || tL_premiumGiftOption.store_product == null) {
                return tL_premiumGiftOption.currency;
            }
        } else {
            ckc ckcVar = this.b;
            if (ckcVar != null && (y21.b() || ckcVar.store_product == null)) {
                return ckcVar.currency;
            }
        }
        ix8 ix8Var = this.g;
        if (ix8Var == null) {
            return "";
        }
        return ix8Var.a().c;
    }

    public final int b() {
        if (this.d == 0) {
            if (f() == 0) {
                return 0;
            }
            if (this.f != 0) {
                int f = (int) ((1.0d - (f() / this.f)) * 100.0d);
                this.d = f;
                if (f == 0) {
                    this.d = -1;
                }
            }
        }
        return this.d;
    }

    public final String c() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption;
        ckc ckcVar;
        if (!y21.b() && (((tL_premiumGiftOption = this.a) == null || tL_premiumGiftOption.store_product != null) && ((ckcVar = this.b) == null || ckcVar.store_product != null))) {
            if (this.g == null) {
                return "";
            }
            ck0.h();
            return ck0.f(a(), 6, e(), false);
        }
        return ck0.h().e(e(), a());
    }

    public final int d() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.months;
        }
        ckc ckcVar = this.b;
        if (ckcVar != null) {
            return ckcVar.months;
        }
        return 1;
    }

    public final long e() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            if (y21.b() || tL_premiumGiftOption.store_product == null) {
                return tL_premiumGiftOption.amount;
            }
        } else {
            ckc ckcVar = this.b;
            if (ckcVar != null && (y21.b() || ckcVar.store_product == null)) {
                return ckcVar.amount;
            }
        }
        ix8 ix8Var = this.g;
        if (ix8Var == null) {
            return 0L;
        }
        return ix8Var.a().b;
    }

    public final long f() {
        if (this.e == 0) {
            long e = e();
            if (e != 0) {
                this.e = e / d();
            }
        }
        return this.e;
    }

    public final long g() {
        ckc ckcVar = this.c;
        if (ckcVar != null) {
            return ckcVar.amount;
        }
        return 0L;
    }

    public final String h() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.store_product;
        }
        ckc ckcVar = this.b;
        if (ckcVar != null) {
            return ckcVar.store_product;
        }
        return null;
    }

    public o35(TLRPC.TL_premiumGiftOption tL_premiumGiftOption) {
        this.a = tL_premiumGiftOption;
        this.b = null;
        this.c = null;
    }
}
