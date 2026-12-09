package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public class im9 implements Parcelable {
    public static final Parcelable.Creator<im9> CREATOR = new e37((byte) 18);
    public pq5 a;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            pq5 pq5Var = this.a;
            if (pq5Var == null) {
                pq5Var = new hm9(this);
                this.a = pq5Var;
            }
            parcel.writeStrongBinder(pq5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
