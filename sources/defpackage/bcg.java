package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class bcg extends c4 {
    public static final Parcelable.Creator<bcg> CREATOR = new sbg((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.b(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
