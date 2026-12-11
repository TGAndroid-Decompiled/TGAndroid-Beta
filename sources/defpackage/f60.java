package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f60 extends c4 {
    public static final Parcelable.Creator<f60> CREATOR = new ytd((byte) 26);
    public final ae4 a;
    public final lqf b;
    public final zjc c;
    public final kvf d;
    public final djd e;
    public final pjd f;
    public final usf h;
    public final ikd n;
    public final k65 r;
    public final nld s;
    public final znd w;
    public final tkd x;

    public f60(ae4 ae4Var, lqf lqfVar, zjc zjcVar, kvf kvfVar, djd djdVar, pjd pjdVar, usf usfVar, ikd ikdVar, k65 k65Var, nld nldVar, znd zndVar, tkd tkdVar) {
        this.a = ae4Var;
        this.c = zjcVar;
        this.b = lqfVar;
        this.d = kvfVar;
        this.e = djdVar;
        this.f = pjdVar;
        this.h = usfVar;
        this.n = ikdVar;
        this.r = k65Var;
        this.s = nldVar;
        this.w = zndVar;
        this.x = tkdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f60)) {
            return false;
        }
        f60 f60Var = (f60) obj;
        if (!d4f.a(this.a, f60Var.a) || !d4f.a(this.b, f60Var.b) || !d4f.a(this.c, f60Var.c) || !d4f.a(this.d, f60Var.d) || !d4f.a(this.e, f60Var.e) || !d4f.a(this.f, f60Var.f) || !d4f.a(this.h, f60Var.h) || !d4f.a(this.n, f60Var.n) || !d4f.a(this.r, f60Var.r) || !d4f.a(this.s, f60Var.s) || !d4f.a(this.w, f60Var.w) || !d4f.a(this.x, f60Var.x)) {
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
        StringBuilder l = gwb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        xz6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        xz6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        xz6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        xz6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return j10.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.k(parcel, 3, this.b, i);
        i7f.k(parcel, 4, this.c, i);
        i7f.k(parcel, 5, this.d, i);
        i7f.k(parcel, 6, this.e, i);
        i7f.k(parcel, 7, this.f, i);
        i7f.k(parcel, 8, this.h, i);
        i7f.k(parcel, 9, this.n, i);
        i7f.k(parcel, 10, this.r, i);
        i7f.k(parcel, 11, this.s, i);
        i7f.k(parcel, 12, this.w, i);
        i7f.k(parcel, 13, this.x, i);
        i7f.s(parcel, r);
    }
}
