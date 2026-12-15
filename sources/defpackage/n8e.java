package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class n8e extends led implements fle {
    public final k2e Z(ez7 ez7Var, w1f w1fVar) {
        k2e ledVar;
        Parcel R = R();
        int i = cwd.a;
        R.writeStrongBinder(ez7Var);
        R.writeInt(1);
        w1fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof k2e) {
                ledVar = (k2e) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ledVar;
    }
}
