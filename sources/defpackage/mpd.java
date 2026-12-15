package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class mpd extends c4 {
    public static final Parcelable.Creator<mpd> CREATOR = new dpd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.b(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
