package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ohd extends c4 {
    public static final Parcelable.Creator<ohd> CREATOR = new lhd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ohd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ohd)) {
            return false;
        }
        ohd ohdVar = (ohd) obj;
        if (this.a == ohdVar.a && this.b == ohdVar.b && this.c == ohdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        m1f.s(parcel, r);
    }
}
