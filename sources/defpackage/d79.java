package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d79 extends c4 {
    public static final Parcelable.Creator<d79> CREATOR = new mkd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public d79(String str, String str2, String str3) {
        j7f.h(str);
        this.a = str;
        j7f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d79)) {
            return false;
        }
        d79 d79Var = (d79) obj;
        if (!h6f.a(this.a, d79Var.a) || !h6f.a(this.b, d79Var.b) || !h6f.a(this.c, d79Var.c)) {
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
        return o40.l(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
