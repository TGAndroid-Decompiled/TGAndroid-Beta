package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class psf extends hcd implements rsf {
    public final nsf Z(px7 px7Var, xsf xsfVar) {
        nsf hcdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = aud.a;
        obtain.writeStrongBinder(px7Var);
        obtain.writeInt(1);
        xsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof nsf) {
                hcdVar = (nsf) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return hcdVar;
    }
}
