package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class kn9 implements Parcelable {
    public static final Parcelable.Creator<kn9> CREATOR = new t37((byte) 18);
    public or5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            or5 or5Var = this.a;
            if (or5Var == null) {
                or5Var = new jn9(this);
                this.a = or5Var;
            }
            parcel.writeStrongBinder(or5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
