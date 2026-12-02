package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m39 extends c4 {
    public static final Parcelable.Creator<m39> CREATOR = new vkd((byte) 2);
    public final yle a;
    public final String b;
    public final String c;
    public final String d;

    public m39(String str, byte[] bArr, String str2, String str3) {
        v2f.h(bArr);
        this.a = yle.o(bArr.length, bArr);
        v2f.h(str);
        this.b = str;
        this.c = str2;
        v2f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m39) {
            m39 m39Var = (m39) obj;
            if (q1f.a(this.a, m39Var.a) && q1f.a(this.b, m39Var.b) && q1f.a(this.c, m39Var.c) && q1f.a(this.d, m39Var.d)) {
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
        StringBuilder p = op8.p("PublicKeyCredentialUserEntity{\n id=", lzd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return z00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a.p());
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.s(parcel, r);
    }
}
