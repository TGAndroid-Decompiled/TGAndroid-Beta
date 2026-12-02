package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u50 extends c4 {
    public static final Parcelable.Creator<u50> CREATOR = new srd((byte) 26);
    public final kd4 a;
    public final gof b;
    public final uhc c;
    public final etf d;
    public final ygd e;
    public final khd f;
    public final pqf h;
    public final did n;
    public final r45 r;
    public final hjd s;
    public final tld w;
    public final oid x;

    public u50(kd4 kd4Var, gof gofVar, uhc uhcVar, etf etfVar, ygd ygdVar, khd khdVar, pqf pqfVar, did didVar, r45 r45Var, hjd hjdVar, tld tldVar, oid oidVar) {
        this.a = kd4Var;
        this.c = uhcVar;
        this.b = gofVar;
        this.d = etfVar;
        this.e = ygdVar;
        this.f = khdVar;
        this.h = pqfVar;
        this.n = didVar;
        this.r = r45Var;
        this.s = hjdVar;
        this.w = tldVar;
        this.x = oidVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u50)) {
            return false;
        }
        u50 u50Var = (u50) obj;
        if (!q1f.a(this.a, u50Var.a) || !q1f.a(this.b, u50Var.b) || !q1f.a(this.c, u50Var.c) || !q1f.a(this.d, u50Var.d) || !q1f.a(this.e, u50Var.e) || !q1f.a(this.f, u50Var.f) || !q1f.a(this.h, u50Var.h) || !q1f.a(this.n, u50Var.n) || !q1f.a(this.r, u50Var.r) || !q1f.a(this.s, u50Var.s) || !q1f.a(this.w, u50Var.w) || !q1f.a(this.x, u50Var.x)) {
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
        StringBuilder l = utb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        ny6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        ny6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        ny6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        ny6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return z00.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.k(parcel, 3, this.b, i);
        w4f.k(parcel, 4, this.c, i);
        w4f.k(parcel, 5, this.d, i);
        w4f.k(parcel, 6, this.e, i);
        w4f.k(parcel, 7, this.f, i);
        w4f.k(parcel, 8, this.h, i);
        w4f.k(parcel, 9, this.n, i);
        w4f.k(parcel, 10, this.r, i);
        w4f.k(parcel, 11, this.s, i);
        w4f.k(parcel, 12, this.w, i);
        w4f.k(parcel, 13, this.x, i);
        w4f.s(parcel, r);
    }
}
