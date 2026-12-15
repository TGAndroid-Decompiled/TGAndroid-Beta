package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class apf extends c4 {
    public static final Parcelable.Creator<apf> CREATOR = new wff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final t1f c;

    public apf(int i, ArrayList arrayList, t1f t1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = t1fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.p(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.s(parcel, r);
    }
}
