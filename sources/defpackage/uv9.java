package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class uv9 implements Parcelable {
    public static final Parcelable.Creator<uv9> CREATOR = new oa7((byte) 18);
    public ex5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            ex5 ex5Var = this.a;
            if (ex5Var == null) {
                ex5Var = new tv9(this);
                this.a = ex5Var;
            }
            parcel.writeStrongBinder(ex5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
