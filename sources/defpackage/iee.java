package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class iee extends c4 {
    public static final Parcelable.Creator<iee> CREATOR = new u8e((byte) 23);
    public final int a;
    public final ArrayList b;

    public iee(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.p(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
