package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vpd extends c4 {
    public static final Parcelable.Creator<vpd> CREATOR = new dpd((byte) 6);
    public final gpd a;
    public final gpd b;

    public vpd(gpd gpdVar, gpd gpdVar2) {
        this.a = gpdVar;
        this.b = gpdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vpd)) {
            return false;
        }
        vpd vpdVar = (vpd) obj;
        if (ef1.d(this.a, vpdVar.a) && ef1.d(this.b, vpdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
