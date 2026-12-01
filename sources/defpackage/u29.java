package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u29 extends c4 {
    public static final Parcelable.Creator<u29> CREATOR = new ujd((byte) 2);
    public final yke a;
    public final String b;
    public final String c;
    public final String d;

    public u29(String str, byte[] bArr, String str2, String str3) {
        w1f.h(bArr);
        this.a = yke.o(bArr.length, bArr);
        w1f.h(str);
        this.b = str;
        this.c = str2;
        w1f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u29) {
            u29 u29Var = (u29) obj;
            if (r0f.a(this.a, u29Var.a) && r0f.a(this.b, u29Var.b) && r0f.a(this.c, u29Var.c) && r0f.a(this.d, u29Var.d)) {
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
        StringBuilder p = yo8.p("PublicKeyCredentialUserEntity{\n id=", kyd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return m00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a.p());
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.s(parcel, r);
    }
}
