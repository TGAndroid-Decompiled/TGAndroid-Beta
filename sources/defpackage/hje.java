package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class hje extends kpd implements awe {
    public final dde Z(l58 l58Var, rcf rcfVar) {
        dde kpdVar;
        Parcel R = R();
        int i = x6e.a;
        R.writeStrongBinder(l58Var);
        R.writeInt(1);
        rcfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof dde) {
                kpdVar = (dde) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return kpdVar;
    }
}
