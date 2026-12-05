package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class f9e extends c4 {
    public static final Parcelable.Creator<f9e> CREATOR = new p2e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public f9e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i | 1);
        q6f.s(parcel, r);
    }
}
