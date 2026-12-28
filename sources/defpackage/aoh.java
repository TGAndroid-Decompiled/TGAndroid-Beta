package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class aoh extends c4 {
    public static final Parcelable.Creator<aoh> CREATOR = new u0h((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public aoh(String str, int i, int i2) {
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
        if (obj != null && aoh.class == obj.getClass()) {
            aoh aohVar = (aoh) obj;
            if (this.b == aohVar.b && this.c == aohVar.c && ((str2 = this.a) == (str = aohVar.a) || (str2 != null && str2.equals(str)))) {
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
        return h50.k(du2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
