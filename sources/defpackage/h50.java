package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h50 extends c4 {
    public static final Parcelable.Creator<h50> CREATOR = new oqd((byte) 26);
    public final oc4 a;
    public final cnf b;
    public final tgc c;
    public final asf d;
    public final vfd e;
    public final hgd f;
    public final lpf h;
    public final ahd n;
    public final w35 r;
    public final eid s;
    public final pkd w;
    public final lhd x;

    public h50(oc4 oc4Var, cnf cnfVar, tgc tgcVar, asf asfVar, vfd vfdVar, hgd hgdVar, lpf lpfVar, ahd ahdVar, w35 w35Var, eid eidVar, pkd pkdVar, lhd lhdVar) {
        this.a = oc4Var;
        this.c = tgcVar;
        this.b = cnfVar;
        this.d = asfVar;
        this.e = vfdVar;
        this.f = hgdVar;
        this.h = lpfVar;
        this.n = ahdVar;
        this.r = w35Var;
        this.s = eidVar;
        this.w = pkdVar;
        this.x = lhdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) obj;
        if (!o0f.a(this.a, h50Var.a) || !o0f.a(this.b, h50Var.b) || !o0f.a(this.c, h50Var.c) || !o0f.a(this.d, h50Var.d) || !o0f.a(this.e, h50Var.e) || !o0f.a(this.f, h50Var.f) || !o0f.a(this.h, h50Var.h) || !o0f.a(this.n, h50Var.n) || !o0f.a(this.r, h50Var.r) || !o0f.a(this.s, h50Var.s) || !o0f.a(this.w, h50Var.w) || !o0f.a(this.x, h50Var.x)) {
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
        StringBuilder m = ksb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        rw6.v(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        rw6.v(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        rw6.v(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        rw6.v(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return m00.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.k(parcel, 3, this.b, i);
        u3f.k(parcel, 4, this.c, i);
        u3f.k(parcel, 5, this.d, i);
        u3f.k(parcel, 6, this.e, i);
        u3f.k(parcel, 7, this.f, i);
        u3f.k(parcel, 8, this.h, i);
        u3f.k(parcel, 9, this.n, i);
        u3f.k(parcel, 10, this.r, i);
        u3f.k(parcel, 11, this.s, i);
        u3f.k(parcel, 12, this.w, i);
        u3f.k(parcel, 13, this.x, i);
        u3f.s(parcel, r);
    }
}
