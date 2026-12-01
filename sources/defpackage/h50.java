package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h50 extends c4 {
    public static final Parcelable.Creator<h50> CREATOR = new sqd((byte) 26);
    public final oc4 a;
    public final gnf b;
    public final zgc c;
    public final esf d;
    public final zfd e;
    public final lgd f;
    public final ppf h;
    public final ehd n;
    public final w35 r;
    public final iid s;
    public final tkd w;
    public final phd x;

    public h50(oc4 oc4Var, gnf gnfVar, zgc zgcVar, esf esfVar, zfd zfdVar, lgd lgdVar, ppf ppfVar, ehd ehdVar, w35 w35Var, iid iidVar, tkd tkdVar, phd phdVar) {
        this.a = oc4Var;
        this.c = zgcVar;
        this.b = gnfVar;
        this.d = esfVar;
        this.e = zfdVar;
        this.f = lgdVar;
        this.h = ppfVar;
        this.n = ehdVar;
        this.r = w35Var;
        this.s = iidVar;
        this.w = tkdVar;
        this.x = phdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) obj;
        if (!s0f.a(this.a, h50Var.a) || !s0f.a(this.b, h50Var.b) || !s0f.a(this.c, h50Var.c) || !s0f.a(this.d, h50Var.d) || !s0f.a(this.e, h50Var.e) || !s0f.a(this.f, h50Var.f) || !s0f.a(this.h, h50Var.h) || !s0f.a(this.n, h50Var.n) || !s0f.a(this.r, h50Var.r) || !s0f.a(this.s, h50Var.s) || !s0f.a(this.w, h50Var.w) || !s0f.a(this.x, h50Var.x)) {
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
        StringBuilder m = psb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        rw6.v(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        rw6.v(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        rw6.v(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        rw6.v(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return m00.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.k(parcel, 3, this.b, i);
        y3f.k(parcel, 4, this.c, i);
        y3f.k(parcel, 5, this.d, i);
        y3f.k(parcel, 6, this.e, i);
        y3f.k(parcel, 7, this.f, i);
        y3f.k(parcel, 8, this.h, i);
        y3f.k(parcel, 9, this.n, i);
        y3f.k(parcel, 10, this.r, i);
        y3f.k(parcel, 11, this.s, i);
        y3f.k(parcel, 12, this.w, i);
        y3f.k(parcel, 13, this.x, i);
        y3f.s(parcel, r);
    }
}
