package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jyf extends yrd implements nyf {
    public final hyf Z(a78 a78Var, vyf vyfVar) {
        hyf yrdVar;
        Parcel R = R();
        int i = m9e.a;
        R.writeStrongBinder(a78Var);
        R.writeInt(1);
        vyfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof hyf) {
                yrdVar = (hyf) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return yrdVar;
    }
}
