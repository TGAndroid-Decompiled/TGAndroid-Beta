package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n69 extends c4 {
    public static final Parcelable.Creator<n69> CREATOR = new f7g((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public n69(String str, String str2, String str3) {
        dvh.h(str);
        this.a = str;
        dvh.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n69)) {
            return false;
        }
        n69 n69Var = (n69) obj;
        if (!tth.a(this.a, n69Var.a) || !tth.a(this.b, n69Var.b) || !tth.a(this.c, n69Var.c)) {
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
        return h50.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
