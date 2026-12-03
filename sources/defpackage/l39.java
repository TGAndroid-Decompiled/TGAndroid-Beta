package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l39 extends c4 {
    public static final Parcelable.Creator<l39> CREATOR = new ukd((byte) 2);
    public final xle a;
    public final String b;
    public final String c;
    public final String d;

    public l39(String str, byte[] bArr, String str2, String str3) {
        u2f.h(bArr);
        this.a = xle.o(bArr.length, bArr);
        u2f.h(str);
        this.b = str;
        this.c = str2;
        u2f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l39) {
            l39 l39Var = (l39) obj;
            if (p1f.a(this.a, l39Var.a) && p1f.a(this.b, l39Var.b) && p1f.a(this.c, l39Var.c) && p1f.a(this.d, l39Var.d)) {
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
        StringBuilder p = np8.p("PublicKeyCredentialUserEntity{\n id=", kzd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return z00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 2, this.a.p());
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.s(parcel, r);
    }
}
