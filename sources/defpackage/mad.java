package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public abstract class mad extends z9d {
    @Override
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return false;
                    }
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ead.b(parcel);
                    b((Bundle) ead.a(parcel));
                    return true;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                ead.b(parcel);
                d((Bundle) ead.a(parcel));
                return true;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            ead.b(parcel);
            c((Bundle) ead.a(parcel));
            return true;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        ead.b(parcel);
        e((Bundle) ead.a(parcel));
        return true;
    }

    public abstract void b(Bundle bundle);

    public abstract void c(Bundle bundle);

    public abstract void d(Bundle bundle);

    public abstract void e(Bundle bundle);
}
