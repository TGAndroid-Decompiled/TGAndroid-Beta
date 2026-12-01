package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v29 extends c4 {
    public static final Parcelable.Creator<v29> CREATOR = new vjd((byte) 2);
    public final zke a;
    public final String b;
    public final String c;
    public final String d;

    public v29(String str, byte[] bArr, String str2, String str3) {
        x1f.h(bArr);
        this.a = zke.o(bArr.length, bArr);
        x1f.h(str);
        this.b = str;
        this.c = str2;
        x1f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v29) {
            v29 v29Var = (v29) obj;
            if (s0f.a(this.a, v29Var.a) && s0f.a(this.b, v29Var.b) && s0f.a(this.c, v29Var.c) && s0f.a(this.d, v29Var.d)) {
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
        StringBuilder p = zo8.p("PublicKeyCredentialUserEntity{\n id=", lyd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return m00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a.p());
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.s(parcel, r);
    }
}
