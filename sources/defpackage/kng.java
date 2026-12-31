package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class kng extends e4 {
    public static final Parcelable.Creator<kng> CREATOR = new bng((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.b(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
