package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class hj9 implements Parcelable {
    public static final Parcelable.Creator<hj9> CREATOR = new q07((byte) 18);
    public do5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            do5 do5Var = this.a;
            if (do5Var == null) {
                do5Var = new gj9(this);
                this.a = do5Var;
            }
            parcel.writeStrongBinder(do5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
