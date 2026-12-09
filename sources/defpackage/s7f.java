package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class s7f {
    public static n0a a(byte[] bArr, Parcelable.Creator creator) {
        o5f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        n0a n0aVar = (n0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return n0aVar;
    }
}
