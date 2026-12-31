package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class nig extends xcg {
    public final byte b = 1;
    public final Object c;

    public nig(bn3 bn3Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = bn3Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        djg djgVar = null;
        mjh mjhVar = null;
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
                    if (queryLocalInterface instanceof djg) {
                        djgVar = (djg) queryLocalInterface;
                    } else {
                        djgVar = new ycg(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                hug.a(parcel);
                jp6 jp6Var = new jp6(djgVar);
                HashMap hashMap = ((p55) ((dz4) obj).b).b;
                if (((o55) hashMap.get(jp6Var)) == null) {
                    hashMap.put(jp6Var, new o55(jp6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                bn3 bn3Var = (bn3) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((e17) bn3Var.b).g();
                } else {
                    ((e17) bn3Var.b).g();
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
                    if (queryLocalInterface2 instanceof mjh) {
                        mjhVar = (mjh) queryLocalInterface2;
                    } else {
                        mjhVar = new ycg(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                hug.a(parcel);
                r55 r55Var = (r55) obj;
                nw3 nw3Var = new nw3(mjhVar);
                hm2 hm2Var = r55Var.a;
                ?? r6 = r55Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = nw3Var;
                r6.accept(obj2);
                hm2Var.r((o2a) hm2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                jo5 T = nw7.T(parcel.readStrongBinder());
                hug.a(parcel);
                ((r42) ((dz4) obj).b).accept((Location) nw7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((l42) ((dz4) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                hug.a(parcel);
                kn5 kn5Var = (kn5) ((dz4) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                kn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((hg6) ((dz4) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((l42) ((dz4) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public nig(dz4 dz4Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = dz4Var;
    }

    public nig(dz4 dz4Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = dz4Var;
    }

    public nig(dz4 dz4Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = dz4Var;
    }

    public nig(dz4 dz4Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = dz4Var;
    }

    public nig(dz4 dz4Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = dz4Var;
    }

    public nig(dz4 dz4Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = dz4Var;
    }

    public nig(r55 r55Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = r55Var;
    }
}
