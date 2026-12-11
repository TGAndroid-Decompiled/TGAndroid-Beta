package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jjf extends tcd implements ojf {
    public final hjf Z(hy7 hy7Var, wjf wjfVar) {
        hjf tcdVar;
        Parcel R = R();
        int i = lud.a;
        R.writeStrongBinder(hy7Var);
        R.writeInt(1);
        wjfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof hjf) {
                tcdVar = (hjf) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return tcdVar;
    }
}
