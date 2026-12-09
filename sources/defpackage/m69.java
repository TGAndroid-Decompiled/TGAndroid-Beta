package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m69 extends c4 {
    public static final Parcelable.Creator<m69> CREATOR = new ind((byte) 2);
    public final loe a;
    public final String b;
    public final String c;
    public final String d;

    public m69(String str, byte[] bArr, String str2, String str3) {
        o5f.h(bArr);
        this.a = loe.o(bArr.length, bArr);
        o5f.h(str);
        this.b = str;
        this.c = str2;
        o5f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m69) {
            m69 m69Var = (m69) obj;
            if (m4f.a(this.a, m69Var.a) && m4f.a(this.b, m69Var.b) && m4f.a(this.c, m69Var.c) && m4f.a(this.d, m69Var.d)) {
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
        StringBuilder p = js8.p("PublicKeyCredentialUserEntity{\n id=", x1e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return k10.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a.p());
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
