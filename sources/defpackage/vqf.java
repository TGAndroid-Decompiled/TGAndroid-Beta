package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class vqf extends nad implements xqf {
    public final tqf Z(zv7 zv7Var, drf drfVar) {
        tqf nadVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = gsd.a;
        obtain.writeStrongBinder(zv7Var);
        obtain.writeInt(1);
        drfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof tqf) {
                nadVar = (tqf) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return nadVar;
    }
}
