package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class olf {
    public static q9a a(byte[] bArr, Parcelable.Creator creator) {
        rjf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        q9a q9aVar = (q9a) creator.createFromParcel(obtain);
        obtain.recycle();
        return q9aVar;
    }
}
