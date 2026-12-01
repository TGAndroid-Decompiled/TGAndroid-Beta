package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class dgf extends n9d implements igf {
    public final bgf Z(iv7 iv7Var, qgf qgfVar) {
        bgf n9dVar;
        Parcel R = R();
        int i = erd.a;
        R.writeStrongBinder(iv7Var);
        R.writeInt(1);
        qgfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof bgf) {
                n9dVar = (bgf) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return n9dVar;
    }
}
