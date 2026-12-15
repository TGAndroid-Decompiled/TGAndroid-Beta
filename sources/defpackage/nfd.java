package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class nfd extends afd {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return false;
                    }
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ffd.b(parcel);
                    b((Bundle) ffd.a(parcel));
                    return true;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                ffd.b(parcel);
                d((Bundle) ffd.a(parcel));
                return true;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            ffd.b(parcel);
            c((Bundle) ffd.a(parcel));
            return true;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        ffd.b(parcel);
        e((Bundle) ffd.a(parcel));
        return true;
    }

    public abstract void b(Bundle bundle);

    public abstract void c(Bundle bundle);

    public abstract void d(Bundle bundle);

    public abstract void e(Bundle bundle);
}
