package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j69 extends c4 {
    public static final Parcelable.Creator<j69> CREATOR = new rid((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public j69(String str, String str2, String str3) {
        o5f.h(str);
        this.a = str;
        o5f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j69)) {
            return false;
        }
        j69 j69Var = (j69) obj;
        if (!m4f.a(this.a, j69Var.a) || !m4f.a(this.b, j69Var.b) || !m4f.a(this.c, j69Var.c)) {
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
        return k10.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
