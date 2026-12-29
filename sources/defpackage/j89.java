package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j89 extends c4 {
    public static final Parcelable.Creator<j89> CREATOR = new mfg((byte) 2);
    public final lgh a;
    public final String b;
    public final String c;
    public final String d;

    public j89(String str, byte[] bArr, String str2, String str3) {
        ryh.h(bArr);
        this.a = lgh.o(bArr.length, bArr);
        ryh.h(str);
        this.b = str;
        this.c = str2;
        ryh.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j89) {
            j89 j89Var = (j89) obj;
            if (kxh.a(this.a, j89Var.a) && kxh.a(this.b, j89Var.b) && kxh.a(this.c, j89Var.c) && kxh.a(this.d, j89Var.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = nu8.p("PublicKeyCredentialUserEntity{\n id=", xug.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return h50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a.p());
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.s(parcel, r);
    }
}
