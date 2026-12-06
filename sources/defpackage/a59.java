package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a59 extends c4 {
    public static final Parcelable.Creator<a59> CREATOR = new yhd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public a59(String str, String str2, String str3) {
        r4f.h(str);
        this.a = str;
        r4f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a59)) {
            return false;
        }
        a59 a59Var = (a59) obj;
        if (!o3f.a(this.a, a59Var.a) || !o3f.a(this.b, a59Var.b) || !o3f.a(this.c, a59Var.c)) {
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
        return f10.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
