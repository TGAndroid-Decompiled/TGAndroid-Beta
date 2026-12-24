package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class gp9 implements Parcelable {
    public static final Parcelable.Creator<gp9> CREATOR = new w47((byte) 18);
    public zr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            zr5 zr5Var = this.a;
            if (zr5Var == null) {
                zr5Var = new fp9(this);
                this.a = zr5Var;
            }
            parcel.writeStrongBinder(zr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
