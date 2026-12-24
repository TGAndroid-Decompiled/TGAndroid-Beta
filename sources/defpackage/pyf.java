package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class pyf extends iid implements ryf {
    public final nyf Z(o08 o08Var, xyf xyfVar) {
        nyf iidVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = c0e.a;
        obtain.writeStrongBinder(o08Var);
        obtain.writeInt(1);
        xyfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof nyf) {
                iidVar = (nyf) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return iidVar;
    }
}
