package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a39 extends e4 {
    public static final Parcelable.Creator<a39> CREATOR = new bng((byte) 2);
    public final znh a;
    public final String b;
    public final String c;
    public final String d;

    public a39(String str, byte[] bArr, String str2, String str3) {
        z6i.h(bArr);
        this.a = znh.o(bArr.length, bArr);
        z6i.h(str);
        this.b = str;
        this.c = str2;
        z6i.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a39) {
            a39 a39Var = (a39) obj;
            if (t5i.a(this.a, a39Var.a) && t5i.a(this.b, a39Var.b) && t5i.a(this.c, a39Var.c) && t5i.a(this.d, a39Var.d)) {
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
        StringBuilder p = qp8.p("PublicKeyCredentialUserEntity{\n id=", u2h.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return c50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a.p());
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
