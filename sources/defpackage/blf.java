package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class blf extends led implements glf {
    public final zkf Z(ez7 ez7Var, olf olfVar) {
        zkf ledVar;
        Parcel R = R();
        int i = cwd.a;
        R.writeStrongBinder(ez7Var);
        R.writeInt(1);
        olfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof zkf) {
                ledVar = (zkf) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ledVar;
    }
}
