package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class c7e extends add implements uje {
    public final y0e Z(uy7 uy7Var, m0f m0fVar) {
        y0e addVar;
        Parcel R = R();
        int i = rud.a;
        R.writeStrongBinder(uy7Var);
        R.writeInt(1);
        m0fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof y0e) {
                addVar = (y0e) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return addVar;
    }
}
