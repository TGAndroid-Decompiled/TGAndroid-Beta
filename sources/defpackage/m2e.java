package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class m2e extends k8d implements ffe {
    public final iwd Z(eu7 eu7Var, xve xveVar) {
        iwd k8dVar;
        Parcel R = R();
        int i = bqd.a;
        R.writeStrongBinder(eu7Var);
        R.writeInt(1);
        xveVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof iwd) {
                k8dVar = (iwd) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return k8dVar;
    }
}
