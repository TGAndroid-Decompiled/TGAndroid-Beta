package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class ho9 implements Parcelable {
    public static final Parcelable.Creator<ho9> CREATOR = new y47((byte) 18);
    public rr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            rr5 rr5Var = this.a;
            if (rr5Var == null) {
                rr5Var = new go9(this);
                this.a = rr5Var;
            }
            parcel.writeStrongBinder(rr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
