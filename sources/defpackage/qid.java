package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qid extends c4 {
    public static final Parcelable.Creator<qid> CREATOR = new vgd((byte) 11);
    public final int a;
    public final fjd b;

    public qid(int i, fjd fjdVar) {
        this.a = i;
        this.b = fjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.s(parcel, r);
    }
}
