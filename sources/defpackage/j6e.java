package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class j6e extends hcd implements bje {
    public final f0e Z(px7 px7Var, sze szeVar) {
        f0e hcdVar;
        Parcel R = R();
        int i = ztd.a;
        R.writeStrongBinder(px7Var);
        R.writeInt(1);
        szeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof f0e) {
                hcdVar = (f0e) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return hcdVar;
    }
}
