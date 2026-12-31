package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u60 extends e4 {
    public static final Parcelable.Creator<u60> CREATOR = new xtg((byte) 26);
    public final gd4 a;
    public final dqi b;
    public final rif c;
    public final bvi d;
    public final ijg e;
    public final tjg f;
    public final msi h;
    public final kkg n;
    public final z55 r;
    public final olg s;
    public final zng w;
    public final vkg x;

    public u60(gd4 gd4Var, dqi dqiVar, rif rifVar, bvi bviVar, ijg ijgVar, tjg tjgVar, msi msiVar, kkg kkgVar, z55 z55Var, olg olgVar, zng zngVar, vkg vkgVar) {
        this.a = gd4Var;
        this.c = rifVar;
        this.b = dqiVar;
        this.d = bviVar;
        this.e = ijgVar;
        this.f = tjgVar;
        this.h = msiVar;
        this.n = kkgVar;
        this.r = z55Var;
        this.s = olgVar;
        this.w = zngVar;
        this.x = vkgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u60)) {
            return false;
        }
        u60 u60Var = (u60) obj;
        if (!t5i.a(this.a, u60Var.a) || !t5i.a(this.b, u60Var.b) || !t5i.a(this.c, u60Var.c) || !t5i.a(this.d, u60Var.d) || !t5i.a(this.e, u60Var.e) || !t5i.a(this.f, u60Var.f) || !t5i.a(this.h, u60Var.h) || !t5i.a(this.n, u60Var.n) || !t5i.a(this.r, u60Var.r) || !t5i.a(this.s, u60Var.s) || !t5i.a(this.w, u60Var.w) || !t5i.a(this.x, u60Var.x)) {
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
        StringBuilder o = loa.o("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        dd8.r(o, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        dd8.r(o, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        dd8.r(o, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        dd8.r(o, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return c50.k(o, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.k(parcel, 3, this.b, i);
        o8i.k(parcel, 4, this.c, i);
        o8i.k(parcel, 5, this.d, i);
        o8i.k(parcel, 6, this.e, i);
        o8i.k(parcel, 7, this.f, i);
        o8i.k(parcel, 8, this.h, i);
        o8i.k(parcel, 9, this.n, i);
        o8i.k(parcel, 10, this.r, i);
        o8i.k(parcel, 11, this.s, i);
        o8i.k(parcel, 12, this.w, i);
        o8i.k(parcel, 13, this.x, i);
        o8i.s(parcel, r);
    }
}
