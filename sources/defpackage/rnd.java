package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class rnd extends c4 {
    public static final Parcelable.Creator<rnd> CREATOR = new ind((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.b(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
