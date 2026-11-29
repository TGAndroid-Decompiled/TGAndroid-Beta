package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class n1f {
    public static jv9 a(byte[] bArr, Parcelable.Creator creator) {
        hze.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        jv9 jv9Var = (jv9) creator.createFromParcel(obtain);
        obtain.recycle();
        return jv9Var;
    }
}
