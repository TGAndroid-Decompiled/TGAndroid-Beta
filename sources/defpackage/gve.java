package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class gve extends c4 {
    public static final Parcelable.Creator<gve> CREATOR = new w7e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public gve(String str, int i, int i2) {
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
        if (obj != null && gve.class == obj.getClass()) {
            gve gveVar = (gve) obj;
            if (this.b == gveVar.b && this.c == gveVar.c && ((str2 = this.a) == (str = gveVar.a) || (str2 != null && str2.equals(str)))) {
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
        return b00.k(ls2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
