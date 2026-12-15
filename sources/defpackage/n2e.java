package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n2e extends c4 {
    public static final Parcelable.Creator<n2e> CREATOR = new y4e((byte) 15);
    public final long a;
    public final vk5[] b;
    public final int c;
    public final boolean d;

    public n2e(long j, vk5[] vk5VarArr, int i, boolean z) {
        this.a = j;
        this.b = vk5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9f.o(parcel, 3, this.b, i);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.s(parcel, r);
    }
}
