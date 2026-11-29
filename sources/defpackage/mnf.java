package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class mnf extends e7d implements onf {
    public final knf Z(gt7 gt7Var, unf unfVar) {
        knf e7dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wod.a;
        obtain.writeStrongBinder(gt7Var);
        obtain.writeInt(1);
        unfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof knf) {
                e7dVar = (knf) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return e7dVar;
    }
}
