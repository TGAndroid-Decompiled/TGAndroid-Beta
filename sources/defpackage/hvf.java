package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class hvf extends yed implements jvf {
    public final fvf Z(kz7 kz7Var, pvf pvfVar) {
        fvf yedVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = rwd.a;
        obtain.writeStrongBinder(kz7Var);
        obtain.writeInt(1);
        pvfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof fvf) {
                yedVar = (fvf) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return yedVar;
    }
}
