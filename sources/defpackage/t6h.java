package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class t6h extends ycg implements kjh {
    public final p0h Z(nw7 nw7Var, zzh zzhVar) {
        p0h ycgVar;
        Parcel R = R();
        int i = kug.a;
        R.writeStrongBinder(nw7Var);
        R.writeInt(1);
        zzhVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof p0h) {
                ycgVar = (p0h) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return ycgVar;
    }
}
