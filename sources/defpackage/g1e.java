package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class g1e extends e7d implements zde {
    public final cvd Z(gt7 gt7Var, que queVar) {
        cvd e7dVar;
        Parcel R = R();
        int i = vod.a;
        R.writeStrongBinder(gt7Var);
        R.writeInt(1);
        queVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof cvd) {
                e7dVar = (cvd) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return e7dVar;
    }
}
