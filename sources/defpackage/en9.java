package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class en9 implements Parcelable {
    public static final Parcelable.Creator<en9> CREATOR = new n37((byte) 18);
    public jr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            jr5 jr5Var = this.a;
            if (jr5Var == null) {
                jr5Var = new dn9(this);
                this.a = jr5Var;
            }
            parcel.writeStrongBinder(jr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
