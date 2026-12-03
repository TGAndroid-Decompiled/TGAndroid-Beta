package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class bgd extends lad {
    public final byte b = 1;
    public final Object c;

    public bgd(bo4 bo4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = bo4Var;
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
                bp6 bp6Var = new bp6(sgdVar);
                HashMap hashMap = ((g45) ((n35) obj).b).b;
                if (((f45) hashMap.get(bp6Var)) == null) {
                    hashMap.put(bp6Var, new f45(bp6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                bo4 bo4Var = (bo4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((aj2) bo4Var.b).w();
                } else {
                    ((aj2) bo4Var.b).w();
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
                i45 i45Var = (i45) obj;
                sp4 sp4Var = new sp4(iheVar);
                rn2 rn2Var = i45Var.a;
                ?? r6 = i45Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = sp4Var;
                r6.accept(obj2);
                rn2Var.m((eu) rn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                uo5 T = yv7.T(parcel.readStrongBinder());
                bsd.a(parcel);
                ((w52) ((n35) obj).b).accept((Location) yv7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((r52) ((n35) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                bsd.a(parcel);
                vn5 vn5Var = (vn5) ((n35) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                vn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((dg6) ((n35) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((r52) ((n35) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public bgd(n35 n35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = n35Var;
    }

    public bgd(n35 n35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = n35Var;
    }

    public bgd(n35 n35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = n35Var;
    }

    public bgd(n35 n35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = n35Var;
    }

    public bgd(n35 n35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = n35Var;
    }

    public bgd(n35 n35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = n35Var;
    }

    public bgd(i45 i45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = i45Var;
    }
}
