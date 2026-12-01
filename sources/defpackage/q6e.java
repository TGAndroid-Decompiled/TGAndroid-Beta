package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class q6e extends c4 {
    public static final Parcelable.Creator<q6e> CREATOR = new zzd((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public q6e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i | 1);
        x3f.s(parcel, r);
    }
}
