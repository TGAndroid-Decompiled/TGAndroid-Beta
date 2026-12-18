package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r60 extends c4 {
    public static final Parcelable.Creator<r60> CREATOR = new k6e((byte) 26);
    public final ei4 a;
    public final y2g b;
    public final uuc c;
    public final w7g d;
    public final xvd e;
    public final iwd f;
    public final h5g h;
    public final zwd n;
    public final tb5 r;
    public final dyd s;
    public final n0e w;
    public final kxd x;

    public r60(ei4 ei4Var, y2g y2gVar, uuc uucVar, w7g w7gVar, xvd xvdVar, iwd iwdVar, h5g h5gVar, zwd zwdVar, tb5 tb5Var, dyd dydVar, n0e n0eVar, kxd kxdVar) {
        this.a = ei4Var;
        this.c = uucVar;
        this.b = y2gVar;
        this.d = w7gVar;
        this.e = xvdVar;
        this.f = iwdVar;
        this.h = h5gVar;
        this.n = zwdVar;
        this.r = tb5Var;
        this.s = dydVar;
        this.w = n0eVar;
        this.x = kxdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r60)) {
            return false;
        }
        r60 r60Var = (r60) obj;
        if (!ghf.a(this.a, r60Var.a) || !ghf.a(this.b, r60Var.b) || !ghf.a(this.c, r60Var.c) || !ghf.a(this.d, r60Var.d) || !ghf.a(this.e, r60Var.e) || !ghf.a(this.f, r60Var.f) || !ghf.a(this.h, r60Var.h) || !ghf.a(this.n, r60Var.n) || !ghf.a(this.r, r60Var.r) || !ghf.a(this.s, r60Var.s) || !ghf.a(this.w, r60Var.w) || !ghf.a(this.x, r60Var.x)) {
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
        StringBuilder j = cyb.j("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        ny6.v(j, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        ny6.v(j, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        ny6.v(j, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        ny6.v(j, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return y40.k(j, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.k(parcel, 3, this.b, i);
        hkf.k(parcel, 4, this.c, i);
        hkf.k(parcel, 5, this.d, i);
        hkf.k(parcel, 6, this.e, i);
        hkf.k(parcel, 7, this.f, i);
        hkf.k(parcel, 8, this.h, i);
        hkf.k(parcel, 9, this.n, i);
        hkf.k(parcel, 10, this.r, i);
        hkf.k(parcel, 11, this.s, i);
        hkf.k(parcel, 12, this.w, i);
        hkf.k(parcel, 13, this.x, i);
        hkf.s(parcel, r);
    }
}
