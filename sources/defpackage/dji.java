package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class dji extends ycg implements iji {
    public final bji Z(nw7 nw7Var, qji qjiVar) {
        bji ycgVar;
        Parcel R = R();
        int i = kug.a;
        R.writeStrongBinder(nw7Var);
        R.writeInt(1);
        qjiVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof bji) {
                ycgVar = (bji) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ycgVar;
    }
}
