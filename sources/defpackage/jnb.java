package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class jnb extends c4 {
    public static final Parcelable.Creator<jnb> CREATOR = new b9d((byte) 0);
    public final int a;
    public List b;

    public jnb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.p(parcel, 2, this.b);
        m1f.s(parcel, r);
    }
}
