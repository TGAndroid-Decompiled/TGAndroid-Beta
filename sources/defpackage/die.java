package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class die extends c4 {
    public static final Parcelable.Creator<die> CREATOR = new f7g((byte) 0);
    public final int a;
    public List b;

    public die(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.p(parcel, 2, this.b);
        n0i.s(parcel, r);
    }
}
