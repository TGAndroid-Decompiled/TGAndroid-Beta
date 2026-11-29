package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n09 extends c4 {
    public static final Parcelable.Creator<n09> CREATOR = new vcd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public n09(String str, String str2, String str3) {
        hze.h(str);
        this.a = str;
        hze.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n09)) {
            return false;
        }
        n09 n09Var = (n09) obj;
        if (!fye.a(this.a, n09Var.a) || !fye.a(this.b, n09Var.b) || !fye.a(this.c, n09Var.c)) {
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
        return b10.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
