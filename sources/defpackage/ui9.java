package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class ui9 implements Parcelable {
    public static final Parcelable.Creator<ui9> CREATOR = new a17((byte) 18);
    public lo5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lo5 lo5Var = this.a;
            if (lo5Var == null) {
                lo5Var = new ti9(this);
                this.a = lo5Var;
            }
            parcel.writeStrongBinder(lo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
