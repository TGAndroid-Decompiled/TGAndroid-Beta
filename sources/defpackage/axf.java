package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class axf extends pqd implements exf {
    public final ywf Z(m68 m68Var, mxf mxfVar) {
        ywf pqdVar;
        Parcel R = R();
        int i = d8e.a;
        R.writeStrongBinder(m68Var);
        R.writeInt(1);
        mxfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof ywf) {
                pqdVar = (ywf) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return pqdVar;
    }
}
