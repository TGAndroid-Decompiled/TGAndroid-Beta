package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tf9 extends c4 {
    public static final Parcelable.Creator<tf9> CREATOR = new d2e((byte) 2);
    public final e3f a;
    public final String b;
    public final String c;
    public final String d;

    public tf9(String str, byte[] bArr, String str2, String str3) {
        zkf.h(bArr);
        this.a = e3f.o(bArr.length, bArr);
        zkf.h(str);
        this.b = str;
        this.c = str2;
        zkf.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tf9) {
            tf9 tf9Var = (tf9) obj;
            if (tjf.a(this.a, tf9Var.a) && tjf.a(this.b, tf9Var.b) && tjf.a(this.c, tf9Var.c) && tjf.a(this.d, tf9Var.d)) {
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
        StringBuilder p = j19.p("PublicKeyCredentialUserEntity{\n id=", ehe.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return y50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a.p());
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
