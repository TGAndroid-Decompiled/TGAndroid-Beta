package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u49 extends c4 {
    public static final Parcelable.Creator<u49> CREATOR = new kmd((byte) 2);
    public final mne a;
    public final String b;
    public final String c;
    public final String d;

    public u49(String str, byte[] bArr, String str2, String str3) {
        n4f.h(bArr);
        this.a = mne.o(bArr.length, bArr);
        n4f.h(str);
        this.b = str;
        this.c = str2;
        n4f.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u49) {
            u49 u49Var = (u49) obj;
            if (k3f.a(this.a, u49Var.a) && k3f.a(this.b, u49Var.b) && k3f.a(this.c, u49Var.c) && k3f.a(this.d, u49Var.d)) {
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
        StringBuilder p = xq8.p("PublicKeyCredentialUserEntity{\n id=", a1e.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return a10.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 2, this.a.p());
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.s(parcel, r);
    }
}
