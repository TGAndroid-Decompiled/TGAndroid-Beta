package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class q6g extends pqd implements s6g {
    public final o6g Z(m68 m68Var, y6g y6gVar) {
        o6g pqdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = e8e.a;
        obtain.writeStrongBinder(m68Var);
        obtain.writeInt(1);
        y6gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof o6g) {
                pqdVar = (o6g) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return pqdVar;
    }
}
