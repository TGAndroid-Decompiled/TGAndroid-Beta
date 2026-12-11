package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class j7f {
    public static e0a a(byte[] bArr, Parcelable.Creator creator) {
        f5f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        e0a e0aVar = (e0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return e0aVar;
    }
}
