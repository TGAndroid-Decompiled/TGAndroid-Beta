package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class u8e extends c4 {
    public static final Parcelable.Creator<u8e> CREATOR = new g3e((byte) 23);
    public final int a;
    public final ArrayList b;

    public u8e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.p(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
