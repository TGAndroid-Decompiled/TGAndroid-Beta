package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class upf extends n9d implements wpf {
    public final spf Z(iv7 iv7Var, cqf cqfVar) {
        spf n9dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = frd.a;
        obtain.writeStrongBinder(iv7Var);
        obtain.writeInt(1);
        cqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof spf) {
                n9dVar = (spf) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return n9dVar;
    }
}
