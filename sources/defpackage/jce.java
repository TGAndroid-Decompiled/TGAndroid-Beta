package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jce extends iid implements cpe {
    public final h6e Z(o08 o08Var, t5f t5fVar) {
        h6e iidVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        t5fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof h6e) {
                iidVar = (h6e) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return iidVar;
    }
}
