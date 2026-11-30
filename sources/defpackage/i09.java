package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i09 extends c4 {
    public static final Parcelable.Creator<i09> CREATOR = new zgd((byte) 2);
    public final die a;
    public final String b;
    public final String c;
    public final String d;

    public i09(String str, byte[] bArr, String str2, String str3) {
        vye.h(bArr);
        this.a = die.o(bArr.length, bArr);
        vye.h(str);
        this.b = str;
        this.c = str2;
        vye.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i09) {
            i09 i09Var = (i09) obj;
            if (txe.a(this.a, i09Var.a) && txe.a(this.b, i09Var.b) && txe.a(this.c, i09Var.c) && txe.a(this.d, i09Var.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder p = km8.p("PublicKeyCredentialUserEntity{\n id=", ivd.b(this.a.p()), ", \n name='");
        p.append(this.b);
        p.append("', \n icon='");
        p.append(this.c);
        p.append("', \n displayName='");
        return b00.k(p, this.d, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a.p());
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.s(parcel, r);
    }
}
