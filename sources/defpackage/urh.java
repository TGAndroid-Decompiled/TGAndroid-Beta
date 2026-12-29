package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class urh extends c4 {
    public static final Parcelable.Creator<urh> CREATOR = new o4h((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public urh(String str, int i, int i2) {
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
        if (obj != null && urh.class == obj.getClass()) {
            urh urhVar = (urh) obj;
            if (this.b == urhVar.b && this.c == urhVar.c && ((str2 = this.a) == (str = urhVar.a) || (str2 != null && str2.equals(str)))) {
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
        return h50.k(eu2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
