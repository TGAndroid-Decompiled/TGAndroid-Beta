package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class nlf extends wed implements slf {
    public final llf Z(iz7 iz7Var, amf amfVar) {
        llf wedVar;
        Parcel R = R();
        int i = owd.a;
        R.writeStrongBinder(iz7Var);
        R.writeInt(1);
        amfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof llf) {
                wedVar = (llf) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return wedVar;
    }
}
