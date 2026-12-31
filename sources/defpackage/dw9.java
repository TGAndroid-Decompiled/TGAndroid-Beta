package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class dw9 extends e4 {
    public static final Parcelable.Creator<dw9> CREATOR = new avh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.k(parcel, 4, this.c, i);
        long j = this.d;
        o8i.q(parcel, 5, 8);
        parcel.writeLong(j);
        o8i.c(parcel, 6, this.e);
        o8i.s(parcel, r);
        this.c = null;
    }
}
