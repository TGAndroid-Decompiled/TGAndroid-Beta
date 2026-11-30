package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class v2f {
    public static hw9 a(byte[] bArr, Parcelable.Creator creator) {
        r0f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        hw9 hw9Var = (hw9) creator.createFromParcel(obtain);
        obtain.recycle();
        return hw9Var;
    }
}
