package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r29 extends c4 {
    public static final Parcelable.Creator<r29> CREATOR = new efd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public r29(String str, String str2, String str3) {
        w1f.h(str);
        this.a = str;
        w1f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r29)) {
            return false;
        }
        r29 r29Var = (r29) obj;
        if (!r0f.a(this.a, r29Var.a) || !r0f.a(this.b, r29Var.b) || !r0f.a(this.c, r29Var.c)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
