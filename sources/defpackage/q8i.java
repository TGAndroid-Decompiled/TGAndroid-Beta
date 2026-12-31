package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class q8i {
    public static ow9 a(byte[] bArr, Parcelable.Creator creator) {
        z6i.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        ow9 ow9Var = (ow9) creator.createFromParcel(obtain);
        obtain.recycle();
        return ow9Var;
    }
}
