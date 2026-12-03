package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j39 extends c4 {
    public static final Parcelable.Creator<j39> CREATOR = new dgd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public j39(String str, String str2, String str3) {
        u2f.h(str);
        this.a = str;
        u2f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j39)) {
            return false;
        }
        j39 j39Var = (j39) obj;
        if (!p1f.a(this.a, j39Var.a) || !p1f.a(this.b, j39Var.b) || !p1f.a(this.c, j39Var.c)) {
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
        return a10.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
