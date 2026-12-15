package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class fvf extends wed implements hvf {
    public final dvf Z(iz7 iz7Var, nvf nvfVar) {
        dvf wedVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = pwd.a;
        obtain.writeStrongBinder(iz7Var);
        obtain.writeInt(1);
        nvfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof dvf) {
                wedVar = (dvf) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return wedVar;
    }
}
