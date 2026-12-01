package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class o3e extends n9d implements hge {
    public final lxd Z(iv7 iv7Var, zwe zweVar) {
        lxd n9dVar;
        Parcel R = R();
        int i = erd.a;
        R.writeStrongBinder(iv7Var);
        R.writeInt(1);
        zweVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof lxd) {
                n9dVar = (lxd) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return n9dVar;
    }
}
