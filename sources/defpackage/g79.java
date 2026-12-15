package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g79 extends c4 {
    public static final Parcelable.Creator<g79> CREATOR = new dpd((byte) 2);
    public final gqe a;
    public final String b;
    public final String c;
    public final String d;

    public g79(String str, byte[] bArr, String str2, String str3) {
        j7f.h(bArr);
        this.a = gqe.o(bArr.length, bArr);
        j7f.h(str);
        this.b = str;
        this.c = str2;
        j7f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g79) {
            g79 g79Var = (g79) obj;
            if (h6f.a(this.a, g79Var.a) && h6f.a(this.b, g79Var.b) && h6f.a(this.c, g79Var.c) && h6f.a(this.d, g79Var.d)) {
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
        StringBuilder p = ct8.p("PublicKeyCredentialUserEntity{\n id=", s3e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return o40.l(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a.p());
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.s(parcel, r);
    }
}
