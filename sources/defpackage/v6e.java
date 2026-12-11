package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class v6e extends tcd implements nje {
    public final s0e Z(hy7 hy7Var, d0f d0fVar) {
        s0e tcdVar;
        Parcel R = R();
        int i = lud.a;
        R.writeStrongBinder(hy7Var);
        R.writeInt(1);
        d0fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof s0e) {
                tcdVar = (s0e) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return tcdVar;
    }
}
