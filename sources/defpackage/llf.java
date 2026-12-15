package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class llf extends ued implements qlf {
    public final jlf Z(hz7 hz7Var, ylf ylfVar) {
        jlf uedVar;
        Parcel R = R();
        int i = mwd.a;
        R.writeStrongBinder(hz7Var);
        R.writeInt(1);
        ylfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof jlf) {
                uedVar = (jlf) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return uedVar;
    }
}
