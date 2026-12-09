package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class itf extends add implements ktf {
    public final gtf Z(uy7 uy7Var, qtf qtfVar) {
        gtf addVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = sud.a;
        obtain.writeStrongBinder(uy7Var);
        obtain.writeInt(1);
        qtfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof gtf) {
                addVar = (gtf) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return addVar;
    }
}
