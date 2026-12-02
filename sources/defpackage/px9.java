package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class px9 extends c4 {
    public static final Parcelable.Creator<px9> CREATOR = new zse((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.k(parcel, 4, this.c, i);
        long j = this.d;
        w4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        w4f.c(parcel, 6, this.e);
        w4f.s(parcel, r);
        this.c = null;
    }
}
