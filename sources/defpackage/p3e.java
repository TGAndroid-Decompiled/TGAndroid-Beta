package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class p3e extends o9d implements ige {
    public final mxd Z(jv7 jv7Var, axe axeVar) {
        mxd o9dVar;
        Parcel R = R();
        int i = frd.a;
        R.writeStrongBinder(jv7Var);
        R.writeInt(1);
        axeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof mxd) {
                o9dVar = (mxd) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return o9dVar;
    }
}
