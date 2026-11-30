package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class t0e extends s6d implements lde {
    public final qud Z(ws7 ws7Var, eue eueVar) {
        qud s6dVar;
        Parcel R = R();
        int i = jod.a;
        R.writeStrongBinder(ws7Var);
        R.writeInt(1);
        eueVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof qud) {
                s6dVar = (qud) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return s6dVar;
    }
}
