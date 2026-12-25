package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class k3c extends c4 {
    public static final Parcelable.Creator<k3c> CREATOR = new msd((byte) 0);
    public final int a;
    public List b;

    public k3c(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.p(parcel, 2, this.b);
        nlf.s(parcel, r);
    }
}
