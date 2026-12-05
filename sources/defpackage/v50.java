package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v50 extends c4 {
    public static final Parcelable.Creator<v50> CREATOR = new htd((byte) 26);
    public final td4 a;
    public final upf b;
    public final jjc c;
    public final tuf d;
    public final mid e;
    public final yid f;
    public final dsf h;
    public final rjd n;
    public final a55 r;
    public final wkd s;
    public final ind w;
    public final ckd x;

    public v50(td4 td4Var, upf upfVar, jjc jjcVar, tuf tufVar, mid midVar, yid yidVar, dsf dsfVar, rjd rjdVar, a55 a55Var, wkd wkdVar, ind indVar, ckd ckdVar) {
        this.a = td4Var;
        this.c = jjcVar;
        this.b = upfVar;
        this.d = tufVar;
        this.e = midVar;
        this.f = yidVar;
        this.h = dsfVar;
        this.n = rjdVar;
        this.r = a55Var;
        this.s = wkdVar;
        this.w = indVar;
        this.x = ckdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        if (!k3f.a(this.a, v50Var.a) || !k3f.a(this.b, v50Var.b) || !k3f.a(this.c, v50Var.c) || !k3f.a(this.d, v50Var.d) || !k3f.a(this.e, v50Var.e) || !k3f.a(this.f, v50Var.f) || !k3f.a(this.h, v50Var.h) || !k3f.a(this.n, v50Var.n) || !k3f.a(this.r, v50Var.r) || !k3f.a(this.s, v50Var.s) || !k3f.a(this.w, v50Var.w) || !k3f.a(this.x, v50Var.x)) {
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
        StringBuilder m = wub.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        wx6.v(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        wx6.v(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        wx6.v(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        wx6.v(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return a10.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.k(parcel, 4, this.c, i);
        q6f.k(parcel, 5, this.d, i);
        q6f.k(parcel, 6, this.e, i);
        q6f.k(parcel, 7, this.f, i);
        q6f.k(parcel, 8, this.h, i);
        q6f.k(parcel, 9, this.n, i);
        q6f.k(parcel, 10, this.r, i);
        q6f.k(parcel, 11, this.s, i);
        q6f.k(parcel, 12, this.w, i);
        q6f.k(parcel, 13, this.x, i);
        q6f.s(parcel, r);
    }
}
