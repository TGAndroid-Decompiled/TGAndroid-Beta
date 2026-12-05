package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class t6f {
    public static hz9 a(byte[] bArr, Parcelable.Creator creator) {
        n4f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        hz9 hz9Var = (hz9) creator.createFromParcel(obtain);
        obtain.recycle();
        return hz9Var;
    }
}
