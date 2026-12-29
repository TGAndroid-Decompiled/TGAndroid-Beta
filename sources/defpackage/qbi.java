package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class qbi extends i5g implements vbi {
    public final obi Z(u08 u08Var, dci dciVar) {
        obi i5gVar;
        Parcel R = R();
        int i = vmg.a;
        R.writeStrongBinder(u08Var);
        R.writeInt(1);
        dciVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof obi) {
                i5gVar = (obi) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return i5gVar;
    }
}
