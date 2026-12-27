package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v1 implements Parcelable.ClassLoaderCreator {
    public final byte a;

    public v1(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return w1.b;
                }
                dld.b("superState must be null");
                return null;
            case 1:
                return new jp9(parcel, classLoader);
            case 2:
                return new uea(parcel, classLoader);
            case 3:
                return new k1e(parcel, classLoader);
            default:
                return new ooe(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new jp9[i];
            case 2:
                return new uea[i];
            case 3:
                return new k1e[i];
            default:
                return new ooe[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                dld.b("superState must be null");
                return null;
            case 1:
                return new jp9(parcel, null);
            case 2:
                return new uea(parcel, null);
            case 3:
                return new k1e(parcel, null);
            default:
                return new ooe(parcel, null);
        }
    }
}
