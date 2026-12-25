package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class re9 extends c4 {
    public static final Parcelable.Creator<re9> CREATOR = new jwd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public re9(String str, String str2, String str3) {
        rjf.h(str);
        this.a = str;
        rjf.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof re9)) {
            return false;
        }
        re9 re9Var = (re9) obj;
        if (!lif.a(this.a, re9Var.a) || !lif.a(this.b, re9Var.b) || !lif.a(this.c, re9Var.c)) {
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
        return y50.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
