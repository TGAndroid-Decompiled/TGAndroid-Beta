package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class b4f {
    public static kx9 a(byte[] bArr, Parcelable.Creator creator) {
        x1f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        kx9 kx9Var = (kx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return kx9Var;
    }
}
