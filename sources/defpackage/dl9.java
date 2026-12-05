package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class dl9 implements Parcelable {
    public static final Parcelable.Creator<dl9> CREATOR = new u17((byte) 18);
    public fp5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            fp5 fp5Var = this.a;
            if (fp5Var == null) {
                fp5Var = new cl9(this);
                this.a = fp5Var;
            }
            parcel.writeStrongBinder(fp5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
