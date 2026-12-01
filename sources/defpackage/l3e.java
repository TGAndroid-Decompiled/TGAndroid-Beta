package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class l3e extends k9d implements ege {
    public final ixd Z(fv7 fv7Var, wwe wweVar) {
        ixd k9dVar;
        Parcel R = R();
        int i = brd.a;
        R.writeStrongBinder(fv7Var);
        R.writeInt(1);
        wweVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof ixd) {
                k9dVar = (ixd) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return k9dVar;
    }
}
