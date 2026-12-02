package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class p4e extends nad implements hhe {
    public final myd Z(zv7 zv7Var, yxe yxeVar) {
        myd nadVar;
        Parcel R = R();
        int i = fsd.a;
        R.writeStrongBinder(zv7Var);
        R.writeInt(1);
        yxeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof myd) {
                nadVar = (myd) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return nadVar;
    }
}
