package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o29 extends c4 {
    public static final Parcelable.Creator<o29> CREATOR = new bfd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public o29(String str, String str2, String str3) {
        t1f.h(str);
        this.a = str;
        t1f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o29)) {
            return false;
        }
        o29 o29Var = (o29) obj;
        if (!o0f.a(this.a, o29Var.a) || !o0f.a(this.b, o29Var.b) || !o0f.a(this.c, o29Var.c)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.s(parcel, r);
    }
}
