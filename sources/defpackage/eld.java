package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class eld extends c4 {
    public static final Parcelable.Creator<eld> CREATOR = new vkd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.b(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
