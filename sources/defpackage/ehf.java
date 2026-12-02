package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class ehf extends nad implements jhf {
    public final chf Z(zv7 zv7Var, rhf rhfVar) {
        chf nadVar;
        Parcel R = R();
        int i = fsd.a;
        R.writeStrongBinder(zv7Var);
        R.writeInt(1);
        rhfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof chf) {
                nadVar = (chf) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return nadVar;
    }
}
