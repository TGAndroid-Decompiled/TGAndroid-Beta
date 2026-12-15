package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g79 extends c4 {
    public static final Parcelable.Creator<g79> CREATOR = new qkd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public g79(String str, String str2, String str3) {
        n7f.h(str);
        this.a = str;
        n7f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g79)) {
            return false;
        }
        g79 g79Var = (g79) obj;
        if (!l6f.a(this.a, g79Var.a) || !l6f.a(this.b, g79Var.b) || !l6f.a(this.c, g79Var.c)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
