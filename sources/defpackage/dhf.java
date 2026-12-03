package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class dhf extends mad implements ihf {
    public final bhf Z(yv7 yv7Var, qhf qhfVar) {
        bhf madVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(yv7Var);
        R.writeInt(1);
        qhfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof bhf) {
                madVar = (bhf) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return madVar;
    }
}
