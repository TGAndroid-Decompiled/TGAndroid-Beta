package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class vdf extends e7d implements aef {
    public final tdf Z(gt7 gt7Var, ief iefVar) {
        tdf e7dVar;
        Parcel R = R();
        int i = vod.a;
        R.writeStrongBinder(gt7Var);
        R.writeInt(1);
        iefVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof tdf) {
                e7dVar = (tdf) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return e7dVar;
    }
}
