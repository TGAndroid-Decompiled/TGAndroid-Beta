package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o1c extends c4 {
    public static final Parcelable.Creator<o1c> CREATOR = new kmd((byte) 9);
    public final m1c a;
    public final String b;

    static {
        new o1c("supported", null);
        new o1c("not-supported", null);
    }

    public o1c(String str, String str2) {
        n4f.h(str);
        try {
            this.a = m1c.a(str);
            this.b = str2;
        } catch (n1c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o1c)) {
            return false;
        }
        o1c o1cVar = (o1c) obj;
        if (!ldf.a(this.a, o1cVar.a) || !ldf.a(this.b, o1cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a.a);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
