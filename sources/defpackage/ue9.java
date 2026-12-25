package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ue9 extends c4 {
    public static final Parcelable.Creator<ue9> CREATOR = new u0e((byte) 2);
    public final v1f a;
    public final String b;
    public final String c;
    public final String d;

    public ue9(String str, byte[] bArr, String str2, String str3) {
        rjf.h(bArr);
        this.a = v1f.o(bArr.length, bArr);
        rjf.h(str);
        this.b = str;
        this.c = str2;
        rjf.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ue9) {
            ue9 ue9Var = (ue9) obj;
            if (lif.a(this.a, ue9Var.a) && lif.a(this.b, ue9Var.b) && lif.a(this.c, ue9Var.c) && lif.a(this.d, ue9Var.d)) {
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
        StringBuilder p = k09.p("PublicKeyCredentialUserEntity{\n id=", zfe.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return y50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a.p());
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.s(parcel, r);
    }
}
