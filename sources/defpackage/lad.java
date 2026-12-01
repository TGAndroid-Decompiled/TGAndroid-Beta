package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lad extends c4 {
    public static final Parcelable.Creator<lad> CREATOR = new p07((byte) 24);
    public final ArrayList a;

    public lad(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.p(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
