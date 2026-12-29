package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g89 extends c4 {
    public static final Parcelable.Creator<g89> CREATOR = new zag((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public g89(String str, String str2, String str3) {
        ryh.h(str);
        this.a = str;
        ryh.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g89)) {
            return false;
        }
        g89 g89Var = (g89) obj;
        if (!kxh.a(this.a, g89Var.a) || !kxh.a(this.b, g89Var.b) || !kxh.a(this.c, g89Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PublicKeyCredentialRpEntity{\n id='");
        sb.append(this.a);
        sb.append("', \n name='");
        sb.append(this.b);
        sb.append("', \n icon='");
        return h50.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
