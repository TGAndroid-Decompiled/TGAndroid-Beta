package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class fwe extends c4 {
    public static final Parcelable.Creator<fwe> CREATOR = new w8e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public fwe(String str, int i, int i2) {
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
        if (obj != null && fwe.class == obj.getClass()) {
            fwe fweVar = (fwe) obj;
            if (this.b == fweVar.b && this.c == fweVar.c && ((str2 = this.a) == (str = fweVar.a) || (str2 != null && str2.equals(str)))) {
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
        return m00.k(et2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
