package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class hid extends scd {
    public final byte b = 0;
    public final Object c;

    public hid(dd3 dd3Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = dd3Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        yid yidVar = null;
        pje pjeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                    if (queryLocalInterface instanceof yid) {
                        yidVar = (yid) queryLocalInterface;
                    } else {
                        yidVar = new tcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                iud.a(parcel);
                zq6 zq6Var = new zq6(yidVar);
                HashMap hashMap = ((a65) ((c35) obj).b).b;
                if (((z55) hashMap.get(zq6Var)) == null) {
                    hashMap.put(zq6Var, new z55(zq6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                dd3 dd3Var = (dd3) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((jj2) dd3Var.b).v();
                } else {
                    ((jj2) dd3Var.b).v();
                }
                parcel2.writeNoException();
                return true;
            case 2:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    if (queryLocalInterface2 instanceof pje) {
                        pjeVar = (pje) queryLocalInterface2;
                    } else {
                        pjeVar = new tcd(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                iud.a(parcel);
                c65 c65Var = (c65) obj;
                it4 it4Var = new it4(pjeVar);
                ao2 ao2Var = c65Var.a;
                ?? r6 = c65Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = it4Var;
                r6.accept(obj2);
                ao2Var.k((f6a) ao2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                mq5 T = hy7.T(parcel.readStrongBinder());
                iud.a(parcel);
                ((c62) ((c35) obj).b).accept((Location) hy7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((w52) ((c35) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                iud.a(parcel);
                np5 np5Var = (np5) ((c35) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                np5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((yh6) ((c35) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((w52) ((c35) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public hid(c35 c35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c35Var;
    }

    public hid(c35 c35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c35Var;
    }

    public hid(c35 c35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c35Var;
    }

    public hid(c35 c35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c35Var;
    }

    public hid(c35 c35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c35Var;
    }

    public hid(c35 c35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c35Var;
    }

    public hid(c65 c65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = c65Var;
    }
}
