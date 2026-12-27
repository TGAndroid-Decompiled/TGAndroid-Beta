package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class grh extends ebf implements irh {
    public final erh Z(v68 v68Var, orh orhVar) {
        erh ebfVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = usf.a;
        obtain.writeStrongBinder(v68Var);
        obtain.writeInt(1);
        orhVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof erh) {
                ebfVar = (erh) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return ebfVar;
    }
}
