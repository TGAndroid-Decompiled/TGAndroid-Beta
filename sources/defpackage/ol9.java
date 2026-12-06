package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class ol9 implements Parcelable {
    public static final Parcelable.Creator<ol9> CREATOR = new a27((byte) 18);
    public lp5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lp5 lp5Var = this.a;
            if (lp5Var == null) {
                lp5Var = new nl9(this);
                this.a = lp5Var;
            }
            parcel.writeStrongBinder(lp5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
