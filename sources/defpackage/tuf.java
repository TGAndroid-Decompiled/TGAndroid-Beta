package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class tuf extends led implements vuf {
    public final ruf Z(ez7 ez7Var, bvf bvfVar) {
        ruf ledVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = dwd.a;
        obtain.writeStrongBinder(ez7Var);
        obtain.writeInt(1);
        bvfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof ruf) {
                ledVar = (ruf) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return ledVar;
    }
}
