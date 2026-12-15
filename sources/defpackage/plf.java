package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class plf extends yed implements ulf {
    public final nlf Z(kz7 kz7Var, cmf cmfVar) {
        nlf yedVar;
        Parcel R = R();
        int i = qwd.a;
        R.writeStrongBinder(kz7Var);
        R.writeInt(1);
        cmfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof nlf) {
                yedVar = (nlf) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return yedVar;
    }
}
