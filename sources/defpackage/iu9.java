package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class iu9 implements Parcelable {
    public static final Parcelable.Creator<iu9> CREATOR = new k97((byte) 18);
    public gw5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            gw5 gw5Var = this.a;
            if (gw5Var == null) {
                gw5Var = new hu9(this);
                this.a = gw5Var;
            }
            parcel.writeStrongBinder(gw5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
