package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class n9f {
    public static n1a a(byte[] bArr, Parcelable.Creator creator) {
        j7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        n1a n1aVar = (n1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return n1aVar;
    }
}
