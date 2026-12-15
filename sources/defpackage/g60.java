package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new zvd((byte) 26);
    public final qe4 a;
    public final osf b;
    public final zlc c;
    public final mxf d;
    public final gld e;
    public final sld f;
    public final xuf h;
    public final lmd n;
    public final c75 r;
    public final pnd s;
    public final bqd w;
    public final wmd x;

    public g60(qe4 qe4Var, osf osfVar, zlc zlcVar, mxf mxfVar, gld gldVar, sld sldVar, xuf xufVar, lmd lmdVar, c75 c75Var, pnd pndVar, bqd bqdVar, wmd wmdVar) {
        this.a = qe4Var;
        this.c = zlcVar;
        this.b = osfVar;
        this.d = mxfVar;
        this.e = gldVar;
        this.f = sldVar;
        this.h = xufVar;
        this.n = lmdVar;
        this.r = c75Var;
        this.s = pndVar;
        this.w = bqdVar;
        this.x = wmdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!h6f.a(this.a, g60Var.a) || !h6f.a(this.b, g60Var.b) || !h6f.a(this.c, g60Var.c) || !h6f.a(this.d, g60Var.d) || !h6f.a(this.e, g60Var.e) || !h6f.a(this.f, g60Var.f) || !h6f.a(this.h, g60Var.h) || !h6f.a(this.n, g60Var.n) || !h6f.a(this.r, g60Var.r) || !h6f.a(this.s, g60Var.s) || !h6f.a(this.w, g60Var.w) || !h6f.a(this.x, g60Var.x)) {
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
        StringBuilder l = j4c.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        d37.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        d37.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        d37.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        d37.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return o40.l(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.k(parcel, 3, this.b, i);
        m9f.k(parcel, 4, this.c, i);
        m9f.k(parcel, 5, this.d, i);
        m9f.k(parcel, 6, this.e, i);
        m9f.k(parcel, 7, this.f, i);
        m9f.k(parcel, 8, this.h, i);
        m9f.k(parcel, 9, this.n, i);
        m9f.k(parcel, 10, this.r, i);
        m9f.k(parcel, 11, this.s, i);
        m9f.k(parcel, 12, this.w, i);
        m9f.k(parcel, 13, this.x, i);
        m9f.s(parcel, r);
    }
}
