package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v50 extends c4 {
    public static final Parcelable.Creator<v50> CREATOR = new rrd((byte) 26);
    public final kd4 a;
    public final fof b;
    public final uhc c;
    public final dtf d;
    public final xgd e;
    public final jhd f;
    public final oqf h;
    public final cid n;
    public final s45 r;
    public final gjd s;
    public final sld w;
    public final nid x;

    public v50(kd4 kd4Var, fof fofVar, uhc uhcVar, dtf dtfVar, xgd xgdVar, jhd jhdVar, oqf oqfVar, cid cidVar, s45 s45Var, gjd gjdVar, sld sldVar, nid nidVar) {
        this.a = kd4Var;
        this.c = uhcVar;
        this.b = fofVar;
        this.d = dtfVar;
        this.e = xgdVar;
        this.f = jhdVar;
        this.h = oqfVar;
        this.n = cidVar;
        this.r = s45Var;
        this.s = gjdVar;
        this.w = sldVar;
        this.x = nidVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        if (!p1f.a(this.a, v50Var.a) || !p1f.a(this.b, v50Var.b) || !p1f.a(this.c, v50Var.c) || !p1f.a(this.d, v50Var.d) || !p1f.a(this.e, v50Var.e) || !p1f.a(this.f, v50Var.f) || !p1f.a(this.h, v50Var.h) || !p1f.a(this.n, v50Var.n) || !p1f.a(this.r, v50Var.r) || !p1f.a(this.s, v50Var.s) || !p1f.a(this.w, v50Var.w) || !p1f.a(this.x, v50Var.x)) {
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
        StringBuilder l = zzb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        x07.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        x07.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        x07.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        x07.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return a10.k(l, valueOf11, "}");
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
