package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class gh9 implements Parcelable {
    public static final Parcelable.Creator<gh9> CREATOR = new jz6((byte) 18);
    public wm5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            wm5 wm5Var = this.a;
            if (wm5Var == null) {
                wm5Var = new fh9(this);
                this.a = wm5Var;
            }
            parcel.writeStrongBinder(wm5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
