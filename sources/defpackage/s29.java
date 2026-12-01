package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s29 extends c4 {
    public static final Parcelable.Creator<s29> CREATOR = new ffd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public s29(String str, String str2, String str3) {
        x1f.h(str);
        this.a = str;
        x1f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s29)) {
            return false;
        }
        s29 s29Var = (s29) obj;
        if (!s0f.a(this.a, s29Var.a) || !s0f.a(this.b, s29Var.b) || !s0f.a(this.c, s29Var.c)) {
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
        return m00.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
