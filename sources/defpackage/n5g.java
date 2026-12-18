package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class n5g extends kpd implements p5g {
    public final l5g Z(l58 l58Var, v5g v5gVar) {
        l5g kpdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = y6e.a;
        obtain.writeStrongBinder(l58Var);
        obtain.writeInt(1);
        v5gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof l5g) {
                kpdVar = (l5g) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return kpdVar;
    }
}
