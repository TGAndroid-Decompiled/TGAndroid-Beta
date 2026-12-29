package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class fzg extends i5g implements wbh {
    public final btg Z(u08 u08Var, lsh lshVar) {
        btg i5gVar;
        Parcel R = R();
        int i = vmg.a;
        R.writeStrongBinder(u08Var);
        R.writeInt(1);
        lshVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof btg) {
                i5gVar = (btg) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return i5gVar;
    }
}
