package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class qhd extends acd {
    public final byte b = 2;
    public final Object c;

    public qhd(yi4 yi4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = yi4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        hid hidVar = null;
        yie yieVar = null;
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
                    if (queryLocalInterface instanceof hid) {
                        hidVar = (hid) queryLocalInterface;
                    } else {
                        hidVar = new bcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                rtd.a(parcel);
                np6 np6Var = new np6(hidVar);
                HashMap hashMap = ((q45) ((x35) obj).b).b;
                if (((p45) hashMap.get(np6Var)) == null) {
                    hashMap.put(np6Var, new p45(np6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                yi4 yi4Var = (yi4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((aj2) yi4Var.b).w();
                } else {
                    ((aj2) yi4Var.b).w();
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
                    if (queryLocalInterface2 instanceof yie) {
                        yieVar = (yie) queryLocalInterface2;
                    } else {
                        yieVar = new bcd(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                rtd.a(parcel);
                s45 s45Var = (s45) obj;
                cq4 cq4Var = new cq4(yieVar);
                rn2 rn2Var = s45Var.a;
                ?? r6 = s45Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = cq4Var;
                r6.accept(obj2);
                rn2Var.j((fu) rn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                dp5 T = ix7.T(parcel.readStrongBinder());
                rtd.a(parcel);
                ((w52) ((x35) obj).b).accept((Location) ix7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((r52) ((x35) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                rtd.a(parcel);
                eo5 eo5Var = (eo5) ((x35) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                eo5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((pg6) ((x35) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((r52) ((x35) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public qhd(x35 x35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = x35Var;
    }

    public qhd(x35 x35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = x35Var;
    }

    public qhd(x35 x35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = x35Var;
    }

    public qhd(x35 x35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = x35Var;
    }

    public qhd(x35 x35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = x35Var;
    }

    public qhd(x35 x35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = x35Var;
    }

    public qhd(s45 s45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = s45Var;
    }
}
