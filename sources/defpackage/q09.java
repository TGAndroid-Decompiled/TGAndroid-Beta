package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class q09 extends c4 {
    public static final Parcelable.Creator<q09> CREATOR = new lhd((byte) 2);
    public final qie a;
    public final String b;
    public final String c;
    public final String d;

    public q09(String str, byte[] bArr, String str2, String str3) {
        hze.h(bArr);
        this.a = qie.o(bArr.length, bArr);
        hze.h(str);
        this.b = str;
        this.c = str2;
        hze.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q09) {
            q09 q09Var = (q09) obj;
            if (fye.a(this.a, q09Var.a) && fye.a(this.b, q09Var.b) && fye.a(this.c, q09Var.c) && fye.a(this.d, q09Var.d)) {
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
        StringBuilder p = um8.p("PublicKeyCredentialUserEntity{\n id=", awd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return b10.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a.p());
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.s(parcel, r);
    }
}
