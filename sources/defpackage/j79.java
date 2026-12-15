package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j79 extends c4 {
    public static final Parcelable.Creator<j79> CREATOR = new hpd((byte) 2);
    public final kqe a;
    public final String b;
    public final String c;
    public final String d;

    public j79(String str, byte[] bArr, String str2, String str3) {
        n7f.h(bArr);
        this.a = kqe.o(bArr.length, bArr);
        n7f.h(str);
        this.b = str;
        this.c = str2;
        n7f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j79) {
            j79 j79Var = (j79) obj;
            if (l6f.a(this.a, j79Var.a) && l6f.a(this.b, j79Var.b) && l6f.a(this.c, j79Var.c) && l6f.a(this.d, j79Var.d)) {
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
        StringBuilder p = ft8.p("PublicKeyCredentialUserEntity{\n id=", w3e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return o40.l(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a.p());
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.s(parcel, r);
    }
}
