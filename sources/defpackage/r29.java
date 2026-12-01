package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r29 extends c4 {
    public static final Parcelable.Creator<r29> CREATOR = new rjd((byte) 2);
    public final vke a;
    public final String b;
    public final String c;
    public final String d;

    public r29(String str, byte[] bArr, String str2, String str3) {
        t1f.h(bArr);
        this.a = vke.o(bArr.length, bArr);
        t1f.h(str);
        this.b = str;
        this.c = str2;
        t1f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r29) {
            r29 r29Var = (r29) obj;
            if (o0f.a(this.a, r29Var.a) && o0f.a(this.b, r29Var.b) && o0f.a(this.c, r29Var.c) && o0f.a(this.d, r29Var.d)) {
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
        StringBuilder p = vo8.p("PublicKeyCredentialUserEntity{\n id=", hyd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return m00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 2, this.a.p());
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.l(parcel, 5, this.d);
        u3f.s(parcel, r);
    }
}
