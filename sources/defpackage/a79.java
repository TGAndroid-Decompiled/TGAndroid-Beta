package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a79 extends c4 {
    public static final Parcelable.Creator<a79> CREATOR = new dkd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public a79(String str, String str2, String str3) {
        z6f.h(str);
        this.a = str;
        z6f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a79)) {
            return false;
        }
        a79 a79Var = (a79) obj;
        if (!x5f.a(this.a, a79Var.a) || !x5f.a(this.b, a79Var.b) || !x5f.a(this.c, a79Var.c)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
