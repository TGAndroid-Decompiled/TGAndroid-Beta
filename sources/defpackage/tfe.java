package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tfe extends c4 {
    public static final Parcelable.Creator<tfe> CREATOR = new u8e((byte) 27);
    public final int a;
    public final cse b;

    public tfe(int i, cse cseVar) {
        this.a = i;
        this.b = cseVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.s(parcel, r);
    }
}
