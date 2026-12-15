package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class okd extends xed {
    public final byte b = 0;
    public final Object c;

    public okd(xl4 xl4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = xl4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        fld fldVar = null;
        wle wleVar = null;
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
                    if (queryLocalInterface instanceof fld) {
                        fldVar = (fld) queryLocalInterface;
                    } else {
                        fldVar = new yed(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                nwd.a(parcel);
                yr6 yr6Var = new yr6(fldVar);
                HashMap hashMap = ((v65) ((c65) obj).b).b;
                if (((u65) hashMap.get(yr6Var)) == null) {
                    hashMap.put(yr6Var, new u65(yr6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                xl4 xl4Var = (xl4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((vj2) xl4Var.b).p();
                } else {
                    ((vj2) xl4Var.b).p();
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
                    if (queryLocalInterface2 instanceof wle) {
                        wleVar = (wle) queryLocalInterface2;
                    } else {
                        wleVar = new yed(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                nwd.a(parcel);
                x65 x65Var = (x65) obj;
                yt4 yt4Var = new yt4(wleVar);
                mo2 mo2Var = x65Var.a;
                ?? r6 = x65Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = yt4Var;
                r6.accept(obj2);
                mo2Var.n((p7a) mo2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                mr5 T = kz7.T(parcel.readStrongBinder());
                nwd.a(parcel);
                ((c62) ((c65) obj).b).accept((Location) kz7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((w52) ((c65) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                nwd.a(parcel);
                nq5 nq5Var = (nq5) ((c65) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                nq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((zi6) ((c65) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((w52) ((c65) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public okd(c65 c65Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c65Var;
    }

    public okd(c65 c65Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c65Var;
    }

    public okd(c65 c65Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c65Var;
    }

    public okd(c65 c65Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c65Var;
    }

    public okd(c65 c65Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c65Var;
    }

    public okd(c65 c65Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c65Var;
    }

    public okd(x65 x65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = x65Var;
    }
}
