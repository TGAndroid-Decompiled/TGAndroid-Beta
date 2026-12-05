package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hsf extends bcd {
    public final psf Z(ix7 ix7Var, bsf bsfVar) {
        psf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = vtd.a;
        obtain.writeStrongBinder(ix7Var);
        obtain.writeInt(1);
        bsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<psf> creator = psf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        psf psfVar = createFromParcel;
        T.recycle();
        return psfVar;
    }
}
