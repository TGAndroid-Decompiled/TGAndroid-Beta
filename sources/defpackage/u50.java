package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u50 extends c4 {
    public static final Parcelable.Creator<u50> CREATOR = new rrd((byte) 26);
    public final jd4 a;
    public final fof b;
    public final thc c;
    public final dtf d;
    public final xgd e;
    public final jhd f;
    public final oqf h;
    public final cid n;
    public final q45 r;
    public final gjd s;
    public final sld w;
    public final nid x;

    public u50(jd4 jd4Var, fof fofVar, thc thcVar, dtf dtfVar, xgd xgdVar, jhd jhdVar, oqf oqfVar, cid cidVar, q45 q45Var, gjd gjdVar, sld sldVar, nid nidVar) {
        this.a = jd4Var;
        this.c = thcVar;
        this.b = fofVar;
        this.d = dtfVar;
        this.e = xgdVar;
        this.f = jhdVar;
        this.h = oqfVar;
        this.n = cidVar;
        this.r = q45Var;
        this.s = gjdVar;
        this.w = sldVar;
        this.x = nidVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u50)) {
            return false;
        }
        u50 u50Var = (u50) obj;
        if (!p1f.a(this.a, u50Var.a) || !p1f.a(this.b, u50Var.b) || !p1f.a(this.c, u50Var.c) || !p1f.a(this.d, u50Var.d) || !p1f.a(this.e, u50Var.e) || !p1f.a(this.f, u50Var.f) || !p1f.a(this.h, u50Var.h) || !p1f.a(this.n, u50Var.n) || !p1f.a(this.r, u50Var.r) || !p1f.a(this.s, u50Var.s) || !p1f.a(this.w, u50Var.w) || !p1f.a(this.x, u50Var.x)) {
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
        StringBuilder l = ttb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        my6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        my6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        my6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        my6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return z00.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.k(parcel, 3, this.b, i);
        v4f.k(parcel, 4, this.c, i);
        v4f.k(parcel, 5, this.d, i);
        v4f.k(parcel, 6, this.e, i);
        v4f.k(parcel, 7, this.f, i);
        v4f.k(parcel, 8, this.h, i);
        v4f.k(parcel, 9, this.n, i);
        v4f.k(parcel, 10, this.r, i);
        v4f.k(parcel, 11, this.s, i);
        v4f.k(parcel, 12, this.w, i);
        v4f.k(parcel, 13, this.x, i);
        v4f.s(parcel, r);
    }
}
