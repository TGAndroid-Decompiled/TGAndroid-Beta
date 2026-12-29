package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class b2a extends c4 {
    public static final Parcelable.Creator<b2a> CREATOR = new mnh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.k(parcel, 4, this.c, i);
        long j = this.d;
        n0i.q(parcel, 5, 8);
        parcel.writeLong(j);
        n0i.c(parcel, 6, this.e);
        n0i.s(parcel, r);
        this.c = null;
    }
}
