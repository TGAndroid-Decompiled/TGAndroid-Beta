package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class sof extends k8d implements uof {
    public final qof Z(eu7 eu7Var, apf apfVar) {
        qof k8dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cqd.a;
        obtain.writeStrongBinder(eu7Var);
        obtain.writeInt(1);
        apfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof qof) {
                k8dVar = (qof) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return k8dVar;
    }
}
