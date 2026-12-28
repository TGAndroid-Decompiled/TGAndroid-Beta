package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class om9 implements Parcelable {
    public static final Parcelable.Creator<om9> CREATOR = new r37((byte) 18);
    public pr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            pr5 pr5Var = this.a;
            if (pr5Var == null) {
                pr5Var = new nm9(this);
                this.a = pr5Var;
            }
            parcel.writeStrongBinder(pr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
