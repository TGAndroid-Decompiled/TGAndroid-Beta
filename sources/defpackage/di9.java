package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class di9 implements Parcelable {
    public static final Parcelable.Creator<di9> CREATOR = new rz6((byte) 18);
    public fn5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            fn5 fn5Var = this.a;
            if (fn5Var == null) {
                fn5Var = new ci9(this);
                this.a = fn5Var;
            }
            parcel.writeStrongBinder(fn5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
