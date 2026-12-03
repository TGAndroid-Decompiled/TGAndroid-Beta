package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class bgd extends lad {
    public final byte b = 1;
    public final Object c;

    public bgd(do4 do4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = do4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        sgd sgdVar = null;
        ihe iheVar = null;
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
                    if (queryLocalInterface instanceof sgd) {
                        sgdVar = (sgd) queryLocalInterface;
                    } else {
                        sgdVar = new mad(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                bsd.a(parcel);
                dp6 dp6Var = new dp6(sgdVar);
                HashMap hashMap = ((i45) ((p35) obj).b).b;
                if (((h45) hashMap.get(dp6Var)) == null) {
                    hashMap.put(dp6Var, new h45(dp6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                do4 do4Var = (do4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((bj2) do4Var.b).w();
                } else {
                    ((bj2) do4Var.b).w();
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
                    if (queryLocalInterface2 instanceof ihe) {
                        iheVar = (ihe) queryLocalInterface2;
                    } else {
                        iheVar = new mad(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                bsd.a(parcel);
                k45 k45Var = (k45) obj;
                up4 up4Var = new up4(iheVar);
                sn2 sn2Var = k45Var.a;
                ?? r6 = k45Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = up4Var;
                r6.accept(obj2);
                sn2Var.m((fu) sn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                wo5 T = zv7.T(parcel.readStrongBinder());
                bsd.a(parcel);
                ((x52) ((p35) obj).b).accept((Location) zv7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((s52) ((p35) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                bsd.a(parcel);
                xn5 xn5Var = (xn5) ((p35) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                xn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((fg6) ((p35) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((s52) ((p35) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public bgd(p35 p35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = p35Var;
    }

    public bgd(p35 p35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = p35Var;
    }

    public bgd(p35 p35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = p35Var;
    }

    public bgd(p35 p35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = p35Var;
    }

    public bgd(p35 p35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = p35Var;
    }

    public bgd(p35 p35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = p35Var;
    }

    public bgd(k45 k45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = k45Var;
    }
}
