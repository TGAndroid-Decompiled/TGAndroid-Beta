package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class ej9 implements Parcelable {
    public static final Parcelable.Creator<ej9> CREATOR = new p07((byte) 18);
    public co5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            co5 co5Var = this.a;
            if (co5Var == null) {
                co5Var = new dj9(this);
                this.a = co5Var;
            }
            parcel.writeStrongBinder(co5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
