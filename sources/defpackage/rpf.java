package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class rpf extends k9d implements tpf {
    public final ppf Z(fv7 fv7Var, zpf zpfVar) {
        ppf k9dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = crd.a;
        obtain.writeStrongBinder(fv7Var);
        obtain.writeInt(1);
        zpfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof ppf) {
                k9dVar = (ppf) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return k9dVar;
    }
}
