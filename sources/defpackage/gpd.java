package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gpd extends c4 {
    public static final Parcelable.Creator<gpd> CREATOR = new dpd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public gpd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpd)) {
            return false;
        }
        gpd gpdVar = (gpd) obj;
        if (this.a == gpdVar.a && this.b == gpdVar.b && this.c == gpdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        m9f.s(parcel, r);
    }
}
