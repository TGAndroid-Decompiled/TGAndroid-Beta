package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new pvd((byte) 26);
    public final oe4 a;
    public final esf b;
    public final slc c;
    public final cxf d;
    public final xkd e;
    public final jld f;
    public final nuf h;
    public final cmd n;
    public final a75 r;
    public final gnd s;
    public final rpd w;
    public final nmd x;

    public g60(oe4 oe4Var, esf esfVar, slc slcVar, cxf cxfVar, xkd xkdVar, jld jldVar, nuf nufVar, cmd cmdVar, a75 a75Var, gnd gndVar, rpd rpdVar, nmd nmdVar) {
        this.a = oe4Var;
        this.c = slcVar;
        this.b = esfVar;
        this.d = cxfVar;
        this.e = xkdVar;
        this.f = jldVar;
        this.h = nufVar;
        this.n = cmdVar;
        this.r = a75Var;
        this.s = gndVar;
        this.w = rpdVar;
        this.x = nmdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!x5f.a(this.a, g60Var.a) || !x5f.a(this.b, g60Var.b) || !x5f.a(this.c, g60Var.c) || !x5f.a(this.d, g60Var.d) || !x5f.a(this.e, g60Var.e) || !x5f.a(this.f, g60Var.f) || !x5f.a(this.h, g60Var.h) || !x5f.a(this.n, g60Var.n) || !x5f.a(this.r, g60Var.r) || !x5f.a(this.s, g60Var.s) || !x5f.a(this.w, g60Var.w) || !x5f.a(this.x, g60Var.x)) {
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
        StringBuilder l = c4c.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        a37.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        a37.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        a37.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        a37.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return o40.l(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.k(parcel, 3, this.b, i);
        c9f.k(parcel, 4, this.c, i);
        c9f.k(parcel, 5, this.d, i);
        c9f.k(parcel, 6, this.e, i);
        c9f.k(parcel, 7, this.f, i);
        c9f.k(parcel, 8, this.h, i);
        c9f.k(parcel, 9, this.n, i);
        c9f.k(parcel, 10, this.r, i);
        c9f.k(parcel, 11, this.s, i);
        c9f.k(parcel, 12, this.w, i);
        c9f.k(parcel, 13, this.x, i);
        c9f.s(parcel, r);
    }
}
