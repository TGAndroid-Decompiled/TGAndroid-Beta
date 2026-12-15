package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class p9f {
    public static o1a a(byte[] bArr, Parcelable.Creator creator) {
        l7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        o1a o1aVar = (o1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return o1aVar;
    }
}
