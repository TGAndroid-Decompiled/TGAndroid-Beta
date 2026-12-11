package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class atf extends tcd implements ctf {
    public final ysf Z(hy7 hy7Var, itf itfVar) {
        ysf tcdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = mud.a;
        obtain.writeStrongBinder(hy7Var);
        obtain.writeInt(1);
        itfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof ysf) {
                tcdVar = (ysf) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return tcdVar;
    }
}
