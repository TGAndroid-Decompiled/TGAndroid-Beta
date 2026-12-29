package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class vfg extends c4 {
    public static final Parcelable.Creator<vfg> CREATOR = new mfg((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.b(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
