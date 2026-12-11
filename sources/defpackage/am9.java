package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class am9 implements Parcelable {
    public static final Parcelable.Creator<am9> CREATOR = new s27((byte) 18);
    public oq5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            oq5 oq5Var = this.a;
            if (oq5Var == null) {
                oq5Var = new zl9(this);
                this.a = oq5Var;
            }
            parcel.writeStrongBinder(oq5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
