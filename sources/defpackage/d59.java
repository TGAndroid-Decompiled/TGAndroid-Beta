package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d59 extends c4 {
    public static final Parcelable.Creator<d59> CREATOR = new pmd((byte) 2);
    public final sne a;
    public final String b;
    public final String c;
    public final String d;

    public d59(String str, byte[] bArr, String str2, String str3) {
        r4f.h(bArr);
        this.a = sne.o(bArr.length, bArr);
        r4f.h(str);
        this.b = str;
        this.c = str2;
        r4f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d59) {
            d59 d59Var = (d59) obj;
            if (o3f.a(this.a, d59Var.a) && o3f.a(this.b, d59Var.b) && o3f.a(this.c, d59Var.c) && o3f.a(this.d, d59Var.d)) {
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
        StringBuilder p = er8.p("PublicKeyCredentialUserEntity{\n id=", e1e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return f10.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a.p());
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.s(parcel, r);
    }
}
