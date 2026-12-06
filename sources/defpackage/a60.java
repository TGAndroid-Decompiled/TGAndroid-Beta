package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a60 extends c4 {
    public static final Parcelable.Creator<a60> CREATOR = new mtd((byte) 26);
    public final xd4 a;
    public final aqf b;
    public final qjc c;
    public final zuf d;
    public final sid e;
    public final ejd f;
    public final jsf h;
    public final xjd n;
    public final g55 r;
    public final bld s;
    public final nnd w;
    public final ikd x;

    public a60(xd4 xd4Var, aqf aqfVar, qjc qjcVar, zuf zufVar, sid sidVar, ejd ejdVar, jsf jsfVar, xjd xjdVar, g55 g55Var, bld bldVar, nnd nndVar, ikd ikdVar) {
        this.a = xd4Var;
        this.c = qjcVar;
        this.b = aqfVar;
        this.d = zufVar;
        this.e = sidVar;
        this.f = ejdVar;
        this.h = jsfVar;
        this.n = xjdVar;
        this.r = g55Var;
        this.s = bldVar;
        this.w = nndVar;
        this.x = ikdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        if (!o3f.a(this.a, a60Var.a) || !o3f.a(this.b, a60Var.b) || !o3f.a(this.c, a60Var.c) || !o3f.a(this.d, a60Var.d) || !o3f.a(this.e, a60Var.e) || !o3f.a(this.f, a60Var.f) || !o3f.a(this.h, a60Var.h) || !o3f.a(this.n, a60Var.n) || !o3f.a(this.r, a60Var.r) || !o3f.a(this.s, a60Var.s) || !o3f.a(this.w, a60Var.w) || !o3f.a(this.x, a60Var.x)) {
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
        StringBuilder l = pvb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        ez6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        ez6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        ez6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        ez6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return f10.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.k(parcel, 3, this.b, i);
        u6f.k(parcel, 4, this.c, i);
        u6f.k(parcel, 5, this.d, i);
        u6f.k(parcel, 6, this.e, i);
        u6f.k(parcel, 7, this.f, i);
        u6f.k(parcel, 8, this.h, i);
        u6f.k(parcel, 9, this.n, i);
        u6f.k(parcel, 10, this.r, i);
        u6f.k(parcel, 11, this.s, i);
        u6f.k(parcel, 12, this.w, i);
        u6f.k(parcel, 13, this.x, i);
        u6f.s(parcel, r);
    }
}
