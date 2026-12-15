package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e79 extends c4 {
    public static final Parcelable.Creator<e79> CREATOR = new okd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public e79(String str, String str2, String str3) {
        l7f.h(str);
        this.a = str;
        l7f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e79)) {
            return false;
        }
        e79 e79Var = (e79) obj;
        if (!j6f.a(this.a, e79Var.a) || !j6f.a(this.b, e79Var.b) || !j6f.a(this.c, e79Var.c)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.s(parcel, r);
    }
}
