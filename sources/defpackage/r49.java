package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r49 extends c4 {
    public static final Parcelable.Creator<r49> CREATOR = new shd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public r49(String str, String str2, String str3) {
        n4f.h(str);
        this.a = str;
        n4f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r49)) {
            return false;
        }
        r49 r49Var = (r49) obj;
        if (!k3f.a(this.a, r49Var.a) || !k3f.a(this.b, r49Var.b) || !k3f.a(this.c, r49Var.c)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
