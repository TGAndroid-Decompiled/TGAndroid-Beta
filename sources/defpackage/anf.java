package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class anf extends s6d implements cnf {
    public final ymf Z(ws7 ws7Var, inf infVar) {
        ymf s6dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = kod.a;
        obtain.writeStrongBinder(ws7Var);
        obtain.writeInt(1);
        infVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof ymf) {
                s6dVar = (ymf) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return s6dVar;
    }
}
