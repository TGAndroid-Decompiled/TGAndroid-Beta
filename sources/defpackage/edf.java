package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class edf extends c4 {
    public static final Parcelable.Creator<edf> CREATOR = new xpe((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public edf(String str, int i, int i2) {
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
        if (obj != null && edf.class == obj.getClass()) {
            edf edfVar = (edf) obj;
            if (this.b == edfVar.b && this.c == edfVar.c && ((str2 = this.a) == (str = edfVar.a) || (str2 != null && str2.equals(str)))) {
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
        return y50.k(yw2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
