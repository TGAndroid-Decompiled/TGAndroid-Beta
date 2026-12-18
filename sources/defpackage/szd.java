package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class szd extends c4 {
    public static final Parcelable.Creator<szd> CREATOR = new pzd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public szd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof szd)) {
            return false;
        }
        szd szdVar = (szd) obj;
        if (this.a == szdVar.a && this.b == szdVar.b && this.c == szdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        hkf.s(parcel, r);
    }
}
