package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class ox9 extends c4 {
    public static final Parcelable.Creator<ox9> CREATOR = new yse((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.k(parcel, 4, this.c, i);
        long j = this.d;
        v4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        v4f.c(parcel, 6, this.e);
        v4f.s(parcel, r);
        this.c = null;
    }
}
