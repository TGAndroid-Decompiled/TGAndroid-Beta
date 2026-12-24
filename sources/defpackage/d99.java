package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d99 extends c4 {
    public static final Parcelable.Creator<d99> CREATOR = new psd((byte) 2);
    public final ste a;
    public final String b;
    public final String c;
    public final String d;

    public d99(String str, byte[] bArr, String str2, String str3) {
        raf.h(bArr);
        this.a = ste.o(bArr.length, bArr);
        raf.h(str);
        this.b = str;
        this.c = str2;
        raf.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d99) {
            d99 d99Var = (d99) obj;
            if (o9f.a(this.a, d99Var.a) && o9f.a(this.b, d99Var.b) && o9f.a(this.c, d99Var.c) && o9f.a(this.d, d99Var.d)) {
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
        StringBuilder p = vu8.p("PublicKeyCredentialUserEntity{\n id=", e7e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return o40.l(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a.p());
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.s(parcel, r);
    }
}
