package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h50 extends c4 {
    public static final Parcelable.Creator<h50> CREATOR = new rqd((byte) 26);
    public final pc4 a;
    public final fnf b;
    public final wgc c;
    public final dsf d;
    public final yfd e;
    public final kgd f;
    public final opf h;
    public final dhd n;
    public final x35 r;
    public final hid s;
    public final skd w;
    public final ohd x;

    public h50(pc4 pc4Var, fnf fnfVar, wgc wgcVar, dsf dsfVar, yfd yfdVar, kgd kgdVar, opf opfVar, dhd dhdVar, x35 x35Var, hid hidVar, skd skdVar, ohd ohdVar) {
        this.a = pc4Var;
        this.c = wgcVar;
        this.b = fnfVar;
        this.d = dsfVar;
        this.e = yfdVar;
        this.f = kgdVar;
        this.h = opfVar;
        this.n = dhdVar;
        this.r = x35Var;
        this.s = hidVar;
        this.w = skdVar;
        this.x = ohdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) obj;
        if (!r0f.a(this.a, h50Var.a) || !r0f.a(this.b, h50Var.b) || !r0f.a(this.c, h50Var.c) || !r0f.a(this.d, h50Var.d) || !r0f.a(this.e, h50Var.e) || !r0f.a(this.f, h50Var.f) || !r0f.a(this.h, h50Var.h) || !r0f.a(this.n, h50Var.n) || !r0f.a(this.r, h50Var.r) || !r0f.a(this.s, h50Var.s) || !r0f.a(this.w, h50Var.w) || !r0f.a(this.x, h50Var.x)) {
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
        StringBuilder m = nsb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        sw6.v(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        sw6.v(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        sw6.v(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        sw6.v(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return m00.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.k(parcel, 3, this.b, i);
        x3f.k(parcel, 4, this.c, i);
        x3f.k(parcel, 5, this.d, i);
        x3f.k(parcel, 6, this.e, i);
        x3f.k(parcel, 7, this.f, i);
        x3f.k(parcel, 8, this.h, i);
        x3f.k(parcel, 9, this.n, i);
        x3f.k(parcel, 10, this.r, i);
        x3f.k(parcel, 11, this.s, i);
        x3f.k(parcel, 12, this.w, i);
        x3f.k(parcel, 13, this.x, i);
        x3f.s(parcel, r);
    }
}
