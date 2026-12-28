package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class nhi extends o1g implements phi {
    public final lhi Z(oz7 oz7Var, vhi vhiVar) {
        lhi o1gVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cjg.a;
        obtain.writeStrongBinder(oz7Var);
        obtain.writeInt(1);
        vhiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof lhi) {
                o1gVar = (lhi) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return o1gVar;
    }
}
