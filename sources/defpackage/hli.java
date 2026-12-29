package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class hli extends i5g implements jli {
    public final fli Z(u08 u08Var, pli pliVar) {
        fli i5gVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wmg.a;
        obtain.writeStrongBinder(u08Var);
        obtain.writeInt(1);
        pliVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof fli) {
                i5gVar = (fli) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return i5gVar;
    }
}
