package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class crd extends c4 {
    public static final Parcelable.Creator<crd> CREATOR = new vkd((byte) 27);
    public final int a;

    public crd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.s(parcel, r);
    }
}
