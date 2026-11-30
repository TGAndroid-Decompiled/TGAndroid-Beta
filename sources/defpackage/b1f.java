package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class b1f {
    public static zu9 a(byte[] bArr, Parcelable.Creator creator) {
        vye.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        zu9 zu9Var = (zu9) creator.createFromParcel(obtain);
        obtain.recycle();
        return zu9Var;
    }
}
