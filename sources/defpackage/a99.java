package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a99 extends c4 {
    public static final Parcelable.Creator<a99> CREATOR = new ynd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public a99(String str, String str2, String str3) {
        raf.h(str);
        this.a = str;
        raf.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a99)) {
            return false;
        }
        a99 a99Var = (a99) obj;
        if (!o9f.a(this.a, a99Var.a) || !o9f.a(this.b, a99Var.b) || !o9f.a(this.c, a99Var.c)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.s(parcel, r);
    }
}
