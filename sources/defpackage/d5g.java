package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class d5g extends ebf implements uhg {
    public final azf Z(v68 v68Var, kyg kygVar) {
        azf ebfVar;
        Parcel R = R();
        int i = tsf.a;
        R.writeStrongBinder(v68Var);
        R.writeInt(1);
        kygVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof azf) {
                ebfVar = (azf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ebfVar;
    }
}
