package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class kvg extends o1g implements c8h {
    public final hpg Z(oz7 oz7Var, roh rohVar) {
        hpg o1gVar;
        Parcel R = R();
        int i = bjg.a;
        R.writeStrongBinder(oz7Var);
        R.writeInt(1);
        rohVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof hpg) {
                o1gVar = (hpg) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return o1gVar;
    }
}
