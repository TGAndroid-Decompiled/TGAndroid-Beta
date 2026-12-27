package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class phh extends ebf implements uhh {
    public final nhh Z(v68 v68Var, bih bihVar) {
        nhh ebfVar;
        Parcel R = R();
        int i = tsf.a;
        R.writeStrongBinder(v68Var);
        R.writeInt(1);
        bihVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof nhh) {
                ebfVar = (nhh) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ebfVar;
    }
}
