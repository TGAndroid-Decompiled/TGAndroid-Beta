package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class vpf extends o9d implements xpf {
    public final tpf Z(jv7 jv7Var, dqf dqfVar) {
        tpf o9dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = grd.a;
        obtain.writeStrongBinder(jv7Var);
        obtain.writeInt(1);
        dqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof tpf) {
                o9dVar = (tpf) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return o9dVar;
    }
}
