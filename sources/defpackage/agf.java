package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class agf extends k9d implements fgf {
    public final yff Z(fv7 fv7Var, ngf ngfVar) {
        yff k9dVar;
        Parcel R = R();
        int i = brd.a;
        R.writeStrongBinder(fv7Var);
        R.writeInt(1);
        ngfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof yff) {
                k9dVar = (yff) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return k9dVar;
    }
}
