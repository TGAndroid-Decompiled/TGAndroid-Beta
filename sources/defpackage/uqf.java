package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class uqf extends mad implements wqf {
    public final sqf Z(yv7 yv7Var, crf crfVar) {
        sqf madVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = fsd.a;
        obtain.writeStrongBinder(yv7Var);
        obtain.writeInt(1);
        crfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof sqf) {
                madVar = (sqf) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return madVar;
    }
}
