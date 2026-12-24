package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r70 extends c4 {
    public static final Parcelable.Creator<r70> CREATOR = new z8e((byte) 26);
    public final ij4 a;
    public final k5g b;
    public final cxc c;
    public final iag d;
    public final lyd e;
    public final wyd f;
    public final t7g h;
    public final nzd n;
    public final cd5 r;
    public final r0e s;
    public final b3e w;
    public final yzd x;

    public r70(ij4 ij4Var, k5g k5gVar, cxc cxcVar, iag iagVar, lyd lydVar, wyd wydVar, t7g t7gVar, nzd nzdVar, cd5 cd5Var, r0e r0eVar, b3e b3eVar, yzd yzdVar) {
        this.a = ij4Var;
        this.c = cxcVar;
        this.b = k5gVar;
        this.d = iagVar;
        this.e = lydVar;
        this.f = wydVar;
        this.h = t7gVar;
        this.n = nzdVar;
        this.r = cd5Var;
        this.s = r0eVar;
        this.w = b3eVar;
        this.x = yzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r70)) {
            return false;
        }
        r70 r70Var = (r70) obj;
        if (!tjf.a(this.a, r70Var.a) || !tjf.a(this.b, r70Var.b) || !tjf.a(this.c, r70Var.c) || !tjf.a(this.d, r70Var.d) || !tjf.a(this.e, r70Var.e) || !tjf.a(this.f, r70Var.f) || !tjf.a(this.h, r70Var.h) || !tjf.a(this.n, r70Var.n) || !tjf.a(this.r, r70Var.r) || !tjf.a(this.s, r70Var.s) || !tjf.a(this.w, r70Var.w) || !tjf.a(this.x, r70Var.x)) {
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
        StringBuilder l = xyb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        yz6.v(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        yz6.v(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        yz6.v(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        yz6.v(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return y50.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.k(parcel, 3, this.b, i);
        umf.k(parcel, 4, this.c, i);
        umf.k(parcel, 5, this.d, i);
        umf.k(parcel, 6, this.e, i);
        umf.k(parcel, 7, this.f, i);
        umf.k(parcel, 8, this.h, i);
        umf.k(parcel, 9, this.n, i);
        umf.k(parcel, 10, this.r, i);
        umf.k(parcel, 11, this.s, i);
        umf.k(parcel, 12, this.w, i);
        umf.k(parcel, 13, this.x, i);
        umf.s(parcel, r);
    }
}
