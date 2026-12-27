package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class h6h {
    public static iaa a(byte[] bArr, Parcelable.Creator creator) {
        g4h.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        iaa iaaVar = (iaa) creator.createFromParcel(obtain);
        obtain.recycle();
        return iaaVar;
    }
}
