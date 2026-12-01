package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jkd extends c4 {
    public static final Parcelable.Creator<jkd> CREATOR = new rjd((byte) 6);
    public final ujd a;
    public final ujd b;

    public jkd(ujd ujdVar, ujd ujdVar2) {
        this.a = ujdVar;
        this.b = ujdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jkd)) {
            return false;
        }
        jkd jkdVar = (jkd) obj;
        if (ee1.d(this.a, jkdVar.a) && ee1.d(this.b, jkdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
