package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d79 extends c4 {
    public static final Parcelable.Creator<d79> CREATOR = new tod((byte) 2);
    public final wpe a;
    public final String b;
    public final String c;
    public final String d;

    public d79(String str, byte[] bArr, String str2, String str3) {
        z6f.h(bArr);
        this.a = wpe.o(bArr.length, bArr);
        z6f.h(str);
        this.b = str;
        this.c = str2;
        z6f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d79) {
            d79 d79Var = (d79) obj;
            if (x5f.a(this.a, d79Var.a) && x5f.a(this.b, d79Var.b) && x5f.a(this.c, d79Var.c) && x5f.a(this.d, d79Var.d)) {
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
        StringBuilder p = zs8.p("PublicKeyCredentialUserEntity{\n id=", i3e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return o40.l(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a.p());
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
