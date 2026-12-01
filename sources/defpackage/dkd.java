package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class dkd extends c4 {
    public static final Parcelable.Creator<dkd> CREATOR = new ujd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.b(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
