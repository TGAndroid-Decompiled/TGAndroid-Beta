package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class bff extends k8d implements gff {
    public final zef Z(eu7 eu7Var, off offVar) {
        zef k8dVar;
        Parcel R = R();
        int i = bqd.a;
        R.writeStrongBinder(eu7Var);
        R.writeInt(1);
        offVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof zef) {
                k8dVar = (zef) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return k8dVar;
    }
}
