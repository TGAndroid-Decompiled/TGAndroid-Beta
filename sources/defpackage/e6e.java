package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class e6e extends bcd implements wie {
    public final b0e Z(ix7 ix7Var, oze ozeVar) {
        b0e bcdVar;
        Parcel R = R();
        int i = utd.a;
        R.writeStrongBinder(ix7Var);
        R.writeInt(1);
        ozeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof b0e) {
                bcdVar = (b0e) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return bcdVar;
    }
}
