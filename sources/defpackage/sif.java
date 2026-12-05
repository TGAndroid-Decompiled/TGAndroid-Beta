package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class sif extends bcd implements xif {
    public final qif Z(ix7 ix7Var, fjf fjfVar) {
        qif bcdVar;
        Parcel R = R();
        int i = utd.a;
        R.writeStrongBinder(ix7Var);
        R.writeInt(1);
        fjfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof qif) {
                bcdVar = (qif) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return bcdVar;
    }
}
