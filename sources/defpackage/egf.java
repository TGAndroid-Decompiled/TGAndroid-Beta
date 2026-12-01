package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class egf extends o9d implements jgf {
    public final cgf Z(jv7 jv7Var, rgf rgfVar) {
        cgf o9dVar;
        Parcel R = R();
        int i = frd.a;
        R.writeStrongBinder(jv7Var);
        R.writeInt(1);
        rgfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof cgf) {
                o9dVar = (cgf) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return o9dVar;
    }
}
