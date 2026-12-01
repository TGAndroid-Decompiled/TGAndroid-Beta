package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class a4f {
    public static jx9 a(byte[] bArr, Parcelable.Creator creator) {
        w1f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        jx9 jx9Var = (jx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return jx9Var;
    }
}
