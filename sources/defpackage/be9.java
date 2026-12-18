package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class be9 extends c4 {
    public static final Parcelable.Creator<be9> CREATOR = new pzd((byte) 2);
    public final q0f a;
    public final String b;
    public final String c;
    public final String d;

    public be9(String str, byte[] bArr, String str2, String str3) {
        mif.h(bArr);
        this.a = q0f.o(bArr.length, bArr);
        mif.h(str);
        this.b = str;
        this.c = str2;
        mif.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof be9) {
            be9 be9Var = (be9) obj;
            if (ghf.a(this.a, be9Var.a) && ghf.a(this.b, be9Var.b) && ghf.a(this.c, be9Var.c) && ghf.a(this.d, be9Var.d)) {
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
        StringBuilder p = wz8.p("PublicKeyCredentialUserEntity{\n id=", oee.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return y40.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a.p());
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.s(parcel, r);
    }
}
