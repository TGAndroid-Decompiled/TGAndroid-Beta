package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p35 {
    public final TLRPC.TL_premiumGiftOption a;
    public final umc b;
    public final umc c;
    public int d;
    public long e;
    public long f;
    public zy8 g;

    public p35(umc umcVar, umc umcVar2) {
        this.a = null;
        this.b = umcVar;
        this.c = nu8.B(umcVar2) ? umcVar2 : null;
    }

    public final String a() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            if (z21.b() || tL_premiumGiftOption.store_product == null) {
                return tL_premiumGiftOption.currency;
            }
        } else {
            umc umcVar = this.b;
            if (umcVar != null && (z21.b() || umcVar.store_product == null)) {
                return umcVar.currency;
            }
        }
        zy8 zy8Var = this.g;
        if (zy8Var == null) {
            return "";
        }
        return zy8Var.a().c;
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
        umc umcVar;
        if (!z21.b() && (((tL_premiumGiftOption = this.a) == null || tL_premiumGiftOption.store_product != null) && ((umcVar = this.b) == null || umcVar.store_product != null))) {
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
        umc umcVar = this.b;
        if (umcVar != null) {
            return umcVar.months;
        }
        return 1;
    }

    public final long e() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            if (z21.b() || tL_premiumGiftOption.store_product == null) {
                return tL_premiumGiftOption.amount;
            }
        } else {
            umc umcVar = this.b;
            if (umcVar != null && (z21.b() || umcVar.store_product == null)) {
                return umcVar.amount;
            }
        }
        zy8 zy8Var = this.g;
        if (zy8Var == null) {
            return 0L;
        }
        return zy8Var.a().b;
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
        umc umcVar = this.c;
        if (umcVar != null) {
            return umcVar.amount;
        }
        return 0L;
    }

    public final String h() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.store_product;
        }
        umc umcVar = this.b;
        if (umcVar != null) {
            return umcVar.store_product;
        }
        return null;
    }

    public p35(TLRPC.TL_premiumGiftOption tL_premiumGiftOption) {
        this.a = tL_premiumGiftOption;
        this.b = null;
        this.c = null;
    }
}
