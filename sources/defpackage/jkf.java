package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class jkf {
    public static c9a a(byte[] bArr, Parcelable.Creator creator) {
        mif.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        c9a c9aVar = (c9a) creator.createFromParcel(obtain);
        obtain.recycle();
        return c9aVar;
    }
}
