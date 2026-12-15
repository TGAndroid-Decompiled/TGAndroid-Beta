package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class hn9 implements Parcelable {
    public static final Parcelable.Creator<hn9> CREATOR = new q37((byte) 18);
    public lr5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lr5 lr5Var = this.a;
            if (lr5Var == null) {
                lr5Var = new gn9(this);
                this.a = lr5Var;
            }
            parcel.writeStrongBinder(lr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
