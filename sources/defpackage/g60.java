package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new nzd((byte) 26);
    public final oe4 a;
    public final awf b;
    public final uoc c;
    public final y0g d;
    public final sod e;
    public final epd f;
    public final jyf h;
    public final xpd n;
    public final n75 r;
    public final brd s;
    public final ntd w;
    public final iqd x;

    public g60(oe4 oe4Var, awf awfVar, uoc uocVar, y0g y0gVar, sod sodVar, epd epdVar, jyf jyfVar, xpd xpdVar, n75 n75Var, brd brdVar, ntd ntdVar, iqd iqdVar) {
        this.a = oe4Var;
        this.c = uocVar;
        this.b = awfVar;
        this.d = y0gVar;
        this.e = sodVar;
        this.f = epdVar;
        this.h = jyfVar;
        this.n = xpdVar;
        this.r = n75Var;
        this.s = brdVar;
        this.w = ntdVar;
        this.x = iqdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!p9f.a(this.a, g60Var.a) || !p9f.a(this.b, g60Var.b) || !p9f.a(this.c, g60Var.c) || !p9f.a(this.d, g60Var.d) || !p9f.a(this.e, g60Var.e) || !p9f.a(this.f, g60Var.f) || !p9f.a(this.h, g60Var.h) || !p9f.a(this.n, g60Var.n) || !p9f.a(this.r, g60Var.r) || !p9f.a(this.s, g60Var.s) || !p9f.a(this.w, g60Var.w) || !p9f.a(this.x, g60Var.x)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String valueOf3 = String.valueOf(this.c);
        String valueOf4 = String.valueOf(this.d);
        String valueOf5 = String.valueOf(this.e);
        String valueOf6 = String.valueOf(this.f);
        String valueOf7 = String.valueOf(this.h);
        String valueOf8 = String.valueOf(this.n);
        String valueOf9 = String.valueOf(this.r);
        String valueOf10 = String.valueOf(this.s);
        String valueOf11 = String.valueOf(this.w);
        StringBuilder l = m0c.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        j47.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        j47.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        j47.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        j47.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return o40.l(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.k(parcel, 3, this.b, i);
        vcf.k(parcel, 4, this.c, i);
        vcf.k(parcel, 5, this.d, i);
        vcf.k(parcel, 6, this.e, i);
        vcf.k(parcel, 7, this.f, i);
        vcf.k(parcel, 8, this.h, i);
        vcf.k(parcel, 9, this.n, i);
        vcf.k(parcel, 10, this.r, i);
        vcf.k(parcel, 11, this.s, i);
        vcf.k(parcel, 12, this.w, i);
        vcf.k(parcel, 13, this.x, i);
        vcf.s(parcel, r);
    }
}
