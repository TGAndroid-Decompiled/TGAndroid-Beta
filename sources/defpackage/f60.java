package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f60 extends c4 {
    public static final Parcelable.Creator<f60> CREATOR = new eud((byte) 26);
    public final be4 a;
    public final tqf b;
    public final jkc c;
    public final svf d;
    public final ljd e;
    public final xjd f;
    public final ctf h;
    public final qkd n;
    public final k65 r;
    public final uld s;
    public final god w;
    public final bld x;

    public f60(be4 be4Var, tqf tqfVar, jkc jkcVar, svf svfVar, ljd ljdVar, xjd xjdVar, ctf ctfVar, qkd qkdVar, k65 k65Var, uld uldVar, god godVar, bld bldVar) {
        this.a = be4Var;
        this.c = jkcVar;
        this.b = tqfVar;
        this.d = svfVar;
        this.e = ljdVar;
        this.f = xjdVar;
        this.h = ctfVar;
        this.n = qkdVar;
        this.r = k65Var;
        this.s = uldVar;
        this.w = godVar;
        this.x = bldVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f60)) {
            return false;
        }
        f60 f60Var = (f60) obj;
        if (!m4f.a(this.a, f60Var.a) || !m4f.a(this.b, f60Var.b) || !m4f.a(this.c, f60Var.c) || !m4f.a(this.d, f60Var.d) || !m4f.a(this.e, f60Var.e) || !m4f.a(this.f, f60Var.f) || !m4f.a(this.h, f60Var.h) || !m4f.a(this.n, f60Var.n) || !m4f.a(this.r, f60Var.r) || !m4f.a(this.s, f60Var.s) || !m4f.a(this.w, f60Var.w) || !m4f.a(this.x, f60Var.x)) {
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
        StringBuilder l = kwb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        j07.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        j07.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        j07.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        j07.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return k10.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.k(parcel, 3, this.b, i);
        r7f.k(parcel, 4, this.c, i);
        r7f.k(parcel, 5, this.d, i);
        r7f.k(parcel, 6, this.e, i);
        r7f.k(parcel, 7, this.f, i);
        r7f.k(parcel, 8, this.h, i);
        r7f.k(parcel, 9, this.n, i);
        r7f.k(parcel, 10, this.r, i);
        r7f.k(parcel, 11, this.s, i);
        r7f.k(parcel, 12, this.w, i);
        r7f.k(parcel, 13, this.x, i);
        r7f.s(parcel, r);
    }
}
