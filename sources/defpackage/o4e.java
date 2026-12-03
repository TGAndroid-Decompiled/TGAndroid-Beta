package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class o4e extends mad implements ghe {
    public final lyd Z(yv7 yv7Var, xxe xxeVar) {
        lyd madVar;
        Parcel R = R();
        int i = esd.a;
        R.writeStrongBinder(yv7Var);
        R.writeInt(1);
        xxeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof lyd) {
                madVar = (lyd) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return madVar;
    }
}
