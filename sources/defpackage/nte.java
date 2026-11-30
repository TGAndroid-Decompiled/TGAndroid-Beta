package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class nte extends c4 {
    public static final Parcelable.Creator<nte> CREATOR = new d6e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public nte(String str, int i, int i2) {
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
        if (obj != null && nte.class == obj.getClass()) {
            nte nteVar = (nte) obj;
            if (this.b == nteVar.b && this.c == nteVar.c && ((str2 = this.a) == (str = nteVar.a) || (str2 != null && str2.equals(str)))) {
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
        return b00.k(ks2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
