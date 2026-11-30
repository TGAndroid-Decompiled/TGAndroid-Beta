package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ihd extends c4 {
    public static final Parcelable.Creator<ihd> CREATOR = new zgd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.b(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
