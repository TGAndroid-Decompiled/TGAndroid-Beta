package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vbg extends c4 {
    public static final Parcelable.Creator<vbg> CREATOR = new sbg((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public vbg(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbg)) {
            return false;
        }
        vbg vbgVar = (vbg) obj;
        if (this.a == vbgVar.a && this.b == vbgVar.b && this.c == vbgVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        wwh.s(parcel, r);
    }
}
