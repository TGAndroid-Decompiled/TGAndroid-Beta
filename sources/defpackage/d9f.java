package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class d9f {
    public static k1a a(byte[] bArr, Parcelable.Creator creator) {
        z6f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        k1a k1aVar = (k1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return k1aVar;
    }
}
