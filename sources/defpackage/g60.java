package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new bwd((byte) 26);
    public final re4 a;
    public final qsf b;
    public final bmc c;
    public final oxf d;
    public final ild e;
    public final uld f;
    public final zuf h;
    public final nmd n;
    public final d75 r;
    public final rnd s;
    public final dqd w;
    public final ymd x;

    public g60(re4 re4Var, qsf qsfVar, bmc bmcVar, oxf oxfVar, ild ildVar, uld uldVar, zuf zufVar, nmd nmdVar, d75 d75Var, rnd rndVar, dqd dqdVar, ymd ymdVar) {
        this.a = re4Var;
        this.c = bmcVar;
        this.b = qsfVar;
        this.d = oxfVar;
        this.e = ildVar;
        this.f = uldVar;
        this.h = zufVar;
        this.n = nmdVar;
        this.r = d75Var;
        this.s = rndVar;
        this.w = dqdVar;
        this.x = ymdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!j6f.a(this.a, g60Var.a) || !j6f.a(this.b, g60Var.b) || !j6f.a(this.c, g60Var.c) || !j6f.a(this.d, g60Var.d) || !j6f.a(this.e, g60Var.e) || !j6f.a(this.f, g60Var.f) || !j6f.a(this.h, g60Var.h) || !j6f.a(this.n, g60Var.n) || !j6f.a(this.r, g60Var.r) || !j6f.a(this.s, g60Var.s) || !j6f.a(this.w, g60Var.w) || !j6f.a(this.x, g60Var.x)) {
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
        StringBuilder l = l4c.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        e37.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        e37.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        e37.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        e37.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return o40.l(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.k(parcel, 3, this.b, i);
        o9f.k(parcel, 4, this.c, i);
        o9f.k(parcel, 5, this.d, i);
        o9f.k(parcel, 6, this.e, i);
        o9f.k(parcel, 7, this.f, i);
        o9f.k(parcel, 8, this.h, i);
        o9f.k(parcel, 9, this.n, i);
        o9f.k(parcel, 10, this.r, i);
        o9f.k(parcel, 11, this.s, i);
        o9f.k(parcel, 12, this.w, i);
        o9f.k(parcel, 13, this.x, i);
        o9f.s(parcel, r);
    }
}
