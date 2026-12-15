package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class dvf extends ued implements fvf {
    public final bvf Z(hz7 hz7Var, lvf lvfVar) {
        bvf uedVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = nwd.a;
        obtain.writeStrongBinder(hz7Var);
        obtain.writeInt(1);
        lvfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof bvf) {
                uedVar = (bvf) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return uedVar;
    }
}
