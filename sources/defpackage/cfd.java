package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class cfd extends m9d {
    public final byte b = 2;
    public final Object c;

    public cfd(uh4 uh4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = uh4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        tfd tfdVar = null;
        kge kgeVar = null;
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
                    if (queryLocalInterface instanceof tfd) {
                        tfdVar = (tfd) queryLocalInterface;
                    } else {
                        tfdVar = new n9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                brd.a(parcel);
                jo6 jo6Var = new jo6(tfdVar);
                HashMap hashMap = ((n35) ((u25) obj).b).b;
                if (((m35) hashMap.get(jo6Var)) == null) {
                    hashMap.put(jo6Var, new m35(jo6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                uh4 uh4Var = (uh4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((ni2) uh4Var.b).s();
                } else {
                    ((ni2) uh4Var.b).s();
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
                    if (queryLocalInterface2 instanceof kge) {
                        kgeVar = (kge) queryLocalInterface2;
                    } else {
                        kgeVar = new n9d(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                brd.a(parcel);
                p35 p35Var = (p35) obj;
                ap4 ap4Var = new ap4(kgeVar);
                dn2 dn2Var = p35Var.a;
                ?? r6 = p35Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = ap4Var;
                r6.accept(obj2);
                dn2Var.j((rt) dn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                bo5 T = iv7.T(parcel.readStrongBinder());
                brd.a(parcel);
                ((j52) ((u25) obj).b).accept((Location) iv7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((e52) ((u25) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                brd.a(parcel);
                cn5 cn5Var = (cn5) ((u25) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                cn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((kf6) ((u25) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((e52) ((u25) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public cfd(u25 u25Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = u25Var;
    }

    public cfd(u25 u25Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = u25Var;
    }

    public cfd(u25 u25Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = u25Var;
    }

    public cfd(u25 u25Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = u25Var;
    }

    public cfd(u25 u25Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = u25Var;
    }

    public cfd(u25 u25Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = u25Var;
    }

    public cfd(p35 p35Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = p35Var;
    }
}
