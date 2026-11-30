package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jdf extends s6d implements odf {
    public final hdf Z(ws7 ws7Var, wdf wdfVar) {
        hdf s6dVar;
        Parcel R = R();
        int i = jod.a;
        R.writeStrongBinder(ws7Var);
        R.writeInt(1);
        wdfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof hdf) {
                s6dVar = (hdf) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return s6dVar;
    }
}
