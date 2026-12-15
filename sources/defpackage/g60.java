package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new dwd((byte) 26);
    public final re4 a;
    public final ssf b;
    public final emc c;
    public final qxf d;
    public final kld e;
    public final wld f;
    public final bvf h;
    public final pmd n;
    public final f75 r;
    public final tnd s;
    public final fqd w;
    public final and x;

    public g60(re4 re4Var, ssf ssfVar, emc emcVar, qxf qxfVar, kld kldVar, wld wldVar, bvf bvfVar, pmd pmdVar, f75 f75Var, tnd tndVar, fqd fqdVar, and andVar) {
        this.a = re4Var;
        this.c = emcVar;
        this.b = ssfVar;
        this.d = qxfVar;
        this.e = kldVar;
        this.f = wldVar;
        this.h = bvfVar;
        this.n = pmdVar;
        this.r = f75Var;
        this.s = tndVar;
        this.w = fqdVar;
        this.x = andVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!l6f.a(this.a, g60Var.a) || !l6f.a(this.b, g60Var.b) || !l6f.a(this.c, g60Var.c) || !l6f.a(this.d, g60Var.d) || !l6f.a(this.e, g60Var.e) || !l6f.a(this.f, g60Var.f) || !l6f.a(this.h, g60Var.h) || !l6f.a(this.n, g60Var.n) || !l6f.a(this.r, g60Var.r) || !l6f.a(this.s, g60Var.s) || !l6f.a(this.w, g60Var.w) || !l6f.a(this.x, g60Var.x)) {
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
        StringBuilder l = n4c.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        g37.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        g37.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        g37.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        g37.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return o40.l(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.k(parcel, 3, this.b, i);
        q9f.k(parcel, 4, this.c, i);
        q9f.k(parcel, 5, this.d, i);
        q9f.k(parcel, 6, this.e, i);
        q9f.k(parcel, 7, this.f, i);
        q9f.k(parcel, 8, this.h, i);
        q9f.k(parcel, 9, this.n, i);
        q9f.k(parcel, 10, this.r, i);
        q9f.k(parcel, 11, this.s, i);
        q9f.k(parcel, 12, this.w, i);
        q9f.k(parcel, 13, this.x, i);
        q9f.s(parcel, r);
    }
}
