package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m4c extends c4 {
    public static final Parcelable.Creator<m4c> CREATOR = new hpd((byte) 9);
    public final k4c a;
    public final String b;

    static {
        new m4c("supported", null);
        new m4c("not-supported", null);
    }

    public m4c(String str, String str2) {
        n7f.h(str);
        try {
            this.a = k4c.a(str);
            this.b = str2;
        } catch (l4c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m4c)) {
            return false;
        }
        m4c m4cVar = (m4c) obj;
        if (!mgf.a(this.a, m4cVar.a) || !mgf.a(this.b, m4cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a.a);
        q9f.l(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
