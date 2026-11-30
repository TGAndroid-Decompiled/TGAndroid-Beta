package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class chd extends c4 {
    public static final Parcelable.Creator<chd> CREATOR = new zgd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public chd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chd)) {
            return false;
        }
        chd chdVar = (chd) obj;
        if (this.a == chdVar.a && this.b == chdVar.b && this.c == chdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        a1f.s(parcel, r);
    }
}
