package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o5e extends c4 {
    public static final Parcelable.Creator<o5e> CREATOR = new zzd((byte) 23);
    public final int a;
    public final ArrayList b;

    public o5e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.p(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
