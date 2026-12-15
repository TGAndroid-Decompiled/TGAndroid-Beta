package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class in9 implements Parcelable {
    public static final Parcelable.Creator<in9> CREATOR = new r37((byte) 18);
    public mr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            mr5 mr5Var = this.a;
            if (mr5Var == null) {
                mr5Var = new hn9(this);
                this.a = mr5Var;
            }
            parcel.writeStrongBinder(mr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
