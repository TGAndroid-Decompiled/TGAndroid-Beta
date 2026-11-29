package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class g8d extends t7d {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return false;
                    }
                    Parcelable.Creator creator = Bundle.CREATOR;
                    y7d.b(parcel);
                    b((Bundle) y7d.a(parcel));
                    return true;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                y7d.b(parcel);
                d((Bundle) y7d.a(parcel));
                return true;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            y7d.b(parcel);
            c((Bundle) y7d.a(parcel));
            return true;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        y7d.b(parcel);
        e((Bundle) y7d.a(parcel));
        return true;
    }

    public abstract void b(Bundle bundle);

    public abstract void c(Bundle bundle);

    public abstract void d(Bundle bundle);

    public abstract void e(Bundle bundle);
}
