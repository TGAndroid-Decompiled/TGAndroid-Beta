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
                une.b("superState must be null");
                return null;
            case 1:
                return new lc9(parcel, classLoader);
            case 2:
                return new v0a(parcel, classLoader);
            case 3:
                return new h4f(parcel, classLoader);
            default:
                return new drf(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new lc9[i];
            case 2:
                return new v0a[i];
            case 3:
                return new h4f[i];
            default:
                return new drf[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                une.b("superState must be null");
                return null;
            case 1:
                return new lc9(parcel, null);
            case 2:
                return new v0a(parcel, null);
            case 3:
                return new h4f(parcel, null);
            default:
                return new drf(parcel, null);
        }
    }
}
