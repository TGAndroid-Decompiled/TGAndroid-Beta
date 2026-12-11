package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class rsb extends c4 {
    public static final Parcelable.Creator<rsb> CREATOR = new qed((byte) 0);
    public final int a;
    public List b;

    public rsb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.p(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
