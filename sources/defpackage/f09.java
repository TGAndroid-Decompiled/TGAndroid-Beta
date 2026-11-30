package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f09 extends c4 {
    public static final Parcelable.Creator<f09> CREATOR = new jcd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public f09(String str, String str2, String str3) {
        vye.h(str);
        this.a = str;
        vye.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f09)) {
            return false;
        }
        f09 f09Var = (f09) obj;
        if (!txe.a(this.a, f09Var.a) || !txe.a(this.b, f09Var.b) || !txe.a(this.c, f09Var.c)) {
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
        return b00.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
