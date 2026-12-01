package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ljf extends c4 {
    public static final Parcelable.Creator<ljf> CREATOR = new haf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final fwe c;

    public ljf(int i, ArrayList arrayList, fwe fweVar) {
        this.a = i;
        this.b = arrayList;
        this.c = fweVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.p(parcel, 2, this.b);
        u3f.k(parcel, 3, this.c, i);
        u3f.s(parcel, r);
    }
}
