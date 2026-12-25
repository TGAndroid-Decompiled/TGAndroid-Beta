package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r70 extends c4 {
    public static final Parcelable.Creator<r70> CREATOR = new q7e((byte) 26);
    public final gj4 a;
    public final b4g b;
    public final tvc c;
    public final z8g d;
    public final cxd e;
    public final nxd f;
    public final k6g h;
    public final eyd n;
    public final zc5 r;
    public final izd s;
    public final s1e w;
    public final pyd x;

    public r70(gj4 gj4Var, b4g b4gVar, tvc tvcVar, z8g z8gVar, cxd cxdVar, nxd nxdVar, k6g k6gVar, eyd eydVar, zc5 zc5Var, izd izdVar, s1e s1eVar, pyd pydVar) {
        this.a = gj4Var;
        this.c = tvcVar;
        this.b = b4gVar;
        this.d = z8gVar;
        this.e = cxdVar;
        this.f = nxdVar;
        this.h = k6gVar;
        this.n = eydVar;
        this.r = zc5Var;
        this.s = izdVar;
        this.w = s1eVar;
        this.x = pydVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r70)) {
            return false;
        }
        r70 r70Var = (r70) obj;
        if (!lif.a(this.a, r70Var.a) || !lif.a(this.b, r70Var.b) || !lif.a(this.c, r70Var.c) || !lif.a(this.d, r70Var.d) || !lif.a(this.e, r70Var.e) || !lif.a(this.f, r70Var.f) || !lif.a(this.h, r70Var.h) || !lif.a(this.n, r70Var.n) || !lif.a(this.r, r70Var.r) || !lif.a(this.s, r70Var.s) || !lif.a(this.w, r70Var.w) || !lif.a(this.x, r70Var.x)) {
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
        StringBuilder m = bxb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        jz6.w(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        jz6.w(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        jz6.w(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        jz6.w(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return y50.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.k(parcel, 3, this.b, i);
        nlf.k(parcel, 4, this.c, i);
        nlf.k(parcel, 5, this.d, i);
        nlf.k(parcel, 6, this.e, i);
        nlf.k(parcel, 7, this.f, i);
        nlf.k(parcel, 8, this.h, i);
        nlf.k(parcel, 9, this.n, i);
        nlf.k(parcel, 10, this.r, i);
        nlf.k(parcel, 11, this.s, i);
        nlf.k(parcel, 12, this.w, i);
        nlf.k(parcel, 13, this.x, i);
        nlf.s(parcel, r);
    }
}
