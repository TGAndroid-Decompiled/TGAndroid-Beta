package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class fre extends e4 {
    public static final Parcelable.Creator<fre> CREATOR = new veg((byte) 0);
    public final int a;
    public List b;

    public fre(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.p(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
