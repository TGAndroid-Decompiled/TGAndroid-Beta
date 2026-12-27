package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class p70 extends c4 {
    public static final Parcelable.Creator<p70> CREATOR = new gsf((byte) 26);
    public final bj4 a;
    public final qoh b;
    public final hge c;
    public final pth d;
    public final shf e;
    public final dif f;
    public final arh h;
    public final uif n;
    public final wc5 r;
    public final yjf s;
    public final imf w;
    public final fjf x;

    public p70(bj4 bj4Var, qoh qohVar, hge hgeVar, pth pthVar, shf shfVar, dif difVar, arh arhVar, uif uifVar, wc5 wc5Var, yjf yjfVar, imf imfVar, fjf fjfVar) {
        this.a = bj4Var;
        this.c = hgeVar;
        this.b = qohVar;
        this.d = pthVar;
        this.e = shfVar;
        this.f = difVar;
        this.h = arhVar;
        this.n = uifVar;
        this.r = wc5Var;
        this.s = yjfVar;
        this.w = imfVar;
        this.x = fjfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p70)) {
            return false;
        }
        p70 p70Var = (p70) obj;
        if (!a3h.a(this.a, p70Var.a) || !a3h.a(this.b, p70Var.b) || !a3h.a(this.c, p70Var.c) || !a3h.a(this.d, p70Var.d) || !a3h.a(this.e, p70Var.e) || !a3h.a(this.f, p70Var.f) || !a3h.a(this.h, p70Var.h) || !a3h.a(this.n, p70Var.n) || !a3h.a(this.r, p70Var.r) || !a3h.a(this.s, p70Var.s) || !a3h.a(this.w, p70Var.w) || !a3h.a(this.x, p70Var.x)) {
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
        StringBuilder m = ayb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        qz6.w(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        qz6.w(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        qz6.w(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        qz6.w(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return w50.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.k(parcel, 3, this.b, i);
        g6h.k(parcel, 4, this.c, i);
        g6h.k(parcel, 5, this.d, i);
        g6h.k(parcel, 6, this.e, i);
        g6h.k(parcel, 7, this.f, i);
        g6h.k(parcel, 8, this.h, i);
        g6h.k(parcel, 9, this.n, i);
        g6h.k(parcel, 10, this.r, i);
        g6h.k(parcel, 11, this.s, i);
        g6h.k(parcel, 12, this.w, i);
        g6h.k(parcel, 13, this.x, i);
        g6h.s(parcel, r);
    }
}
