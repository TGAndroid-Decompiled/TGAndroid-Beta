package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class r9f {
    public static q1a a(byte[] bArr, Parcelable.Creator creator) {
        n7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        q1a q1aVar = (q1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return q1aVar;
    }
}
