package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qf9 extends c4 {
    public static final Parcelable.Creator<qf9> CREATOR = new klf((byte) 2);
    public final kmg a;
    public final String b;
    public final String c;
    public final String d;

    public qf9(String str, byte[] bArr, String str2, String str3) {
        g4h.h(bArr);
        this.a = kmg.o(bArr.length, bArr);
        g4h.h(str);
        this.b = str;
        this.c = str2;
        g4h.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qf9) {
            qf9 qf9Var = (qf9) obj;
            if (a3h.a(this.a, qf9Var.a) && a3h.a(this.b, qf9Var.b) && a3h.a(this.c, qf9Var.c) && a3h.a(this.d, qf9Var.d)) {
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
        StringBuilder p = g19.p("PublicKeyCredentialUserEntity{\n id=", o0g.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return w50.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a.p());
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
