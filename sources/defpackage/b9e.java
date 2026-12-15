package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class b9e extends yed implements tle {
    public final y2e Z(kz7 kz7Var, k2f k2fVar) {
        y2e yedVar;
        Parcel R = R();
        int i = qwd.a;
        R.writeStrongBinder(kz7Var);
        R.writeInt(1);
        k2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof y2e) {
                yedVar = (y2e) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return yedVar;
    }
}
