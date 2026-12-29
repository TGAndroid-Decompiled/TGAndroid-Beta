package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class p0i {
    public static m2a a(byte[] bArr, Parcelable.Creator creator) {
        ryh.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        m2a m2aVar = (m2a) creator.createFromParcel(obtain);
        obtain.recycle();
        return m2aVar;
    }
}
