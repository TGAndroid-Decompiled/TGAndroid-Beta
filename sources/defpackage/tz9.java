package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class tz9 extends c4 {
    public static final Parcelable.Creator<tz9> CREATOR = new eve((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.k(parcel, 4, this.c, i);
        long j = this.d;
        i7f.q(parcel, 5, 8);
        parcel.writeLong(j);
        i7f.c(parcel, 6, this.e);
        i7f.s(parcel, r);
        this.c = null;
    }
}
