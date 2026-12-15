package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class t1f extends c4 {
    public static final Parcelable.Creator<t1f> CREATOR = new lee((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public t1f(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (obj != null && t1f.class == obj.getClass()) {
            t1f t1fVar = (t1f) obj;
            if (this.b == t1fVar.b && this.c == t1fVar.c && ((str2 = this.a) == (str = t1fVar.a) || (str2 != null && str2.equals(str)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return o40.l(zu2.n("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
