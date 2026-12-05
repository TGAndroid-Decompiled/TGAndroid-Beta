package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nmd extends c4 {
    public static final Parcelable.Creator<nmd> CREATOR = new kmd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public nmd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nmd)) {
            return false;
        }
        nmd nmdVar = (nmd) obj;
        if (this.a == nmdVar.a && this.b == nmdVar.b && this.c == nmdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        q6f.s(parcel, r);
    }
}
