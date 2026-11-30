package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jjd extends c4 {
    public static final Parcelable.Creator<jjd> CREATOR = new rid((byte) 6);
    public final uid a;
    public final uid b;

    public jjd(uid uidVar, uid uidVar2) {
        this.a = uidVar;
        this.b = uidVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jjd)) {
            return false;
        }
        jjd jjdVar = (jjd) obj;
        if (sd1.d(this.a, jjdVar.a) && sd1.d(this.b, jjdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
