package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jsf extends bcd implements lsf {
    public final hsf Z(ix7 ix7Var, rsf rsfVar) {
        hsf bcdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = vtd.a;
        obtain.writeStrongBinder(ix7Var);
        obtain.writeInt(1);
        rsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof hsf) {
                bcdVar = (hsf) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return bcdVar;
    }
}
