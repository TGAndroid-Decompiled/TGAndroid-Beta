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
                vce.b("superState must be null");
                return null;
            case 1:
                return new eg9(parcel, classLoader);
            case 2:
                return new z4a(parcel, classLoader);
            case 3:
                return new kse(parcel, classLoader);
            default:
                return new cff(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new eg9[i];
            case 2:
                return new z4a[i];
            case 3:
                return new kse[i];
            default:
                return new cff[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                vce.b("superState must be null");
                return null;
            case 1:
                return new eg9(parcel, null);
            case 2:
                return new z4a(parcel, null);
            case 3:
                return new kse(parcel, null);
            default:
                return new cff(parcel, null);
        }
    }
}
