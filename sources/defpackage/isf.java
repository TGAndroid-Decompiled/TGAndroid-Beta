package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class isf extends c4 {
    public static final Parcelable.Creator<isf> CREATOR = new ejf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final b5f c;

    public isf(int i, ArrayList arrayList, b5f b5fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = b5fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.p(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.s(parcel, r);
    }
}
