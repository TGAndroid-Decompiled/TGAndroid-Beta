package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ssd extends c4 {
    public static final Parcelable.Creator<ssd> CREATOR = new psd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ssd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ssd)) {
            return false;
        }
        ssd ssdVar = (ssd) obj;
        if (this.a == ssdVar.a && this.b == ssdVar.b && this.c == ssdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        ucf.s(parcel, r);
    }
}
