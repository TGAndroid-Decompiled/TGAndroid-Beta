package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class ssi extends ycg implements usi {
    public final qsi Z(nw7 nw7Var, ati atiVar) {
        qsi ycgVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = lug.a;
        obtain.writeStrongBinder(nw7Var);
        obtain.writeInt(1);
        atiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof qsi) {
                ycgVar = (qsi) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return ycgVar;
    }
}
