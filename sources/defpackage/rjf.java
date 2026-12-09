package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class rjf extends add implements wjf {
    public final pjf Z(uy7 uy7Var, ekf ekfVar) {
        pjf addVar;
        Parcel R = R();
        int i = rud.a;
        R.writeStrongBinder(uy7Var);
        R.writeInt(1);
        ekfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof pjf) {
                addVar = (pjf) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return addVar;
    }
}
