package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class oke extends pqd implements fxe {
    public final lee Z(m68 m68Var, vdf vdfVar) {
        lee pqdVar;
        Parcel R = R();
        int i = d8e.a;
        R.writeStrongBinder(m68Var);
        R.writeInt(1);
        vdfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof lee) {
                pqdVar = (lee) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return pqdVar;
    }
}
