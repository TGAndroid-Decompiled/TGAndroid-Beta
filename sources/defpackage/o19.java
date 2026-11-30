package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o19 extends c4 {
    public static final Parcelable.Creator<o19> CREATOR = new bed((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public o19(String str, String str2, String str3) {
        r0f.h(str);
        this.a = str;
        r0f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o19)) {
            return false;
        }
        o19 o19Var = (o19) obj;
        if (!nze.a(this.a, o19Var.a) || !nze.a(this.b, o19Var.b) || !nze.a(this.c, o19Var.c)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
