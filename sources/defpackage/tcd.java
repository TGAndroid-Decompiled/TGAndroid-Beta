package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class tcd extends d7d {
    public final byte b = 1;
    public final Object c;

    public tcd(ux4 ux4Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = ux4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        kdd kddVar = null;
        bee beeVar = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                    if (queryLocalInterface instanceof kdd) {
                        kddVar = (kdd) queryLocalInterface;
                    } else {
                        kddVar = new e7d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                sod.a(parcel);
                cn6 cn6Var = new cn6(kddVar);
                HashMap hashMap = ((p25) ((ux4) obj).b).b;
                if (((o25) hashMap.get(cn6Var)) == null) {
                    hashMap.put(cn6Var, new o25(cn6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    if (queryLocalInterface2 instanceof bee) {
                        beeVar = (bee) queryLocalInterface2;
                    } else {
                        beeVar = new e7d(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                sod.a(parcel);
                r25 r25Var = (r25) obj;
                do4 do4Var = new do4(beeVar);
                hn2 hn2Var = r25Var.a;
                ?? r5 = r25Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = do4Var;
                r5.accept(obj2);
                hn2Var.k((su) hn2Var.b);
                parcel2.writeNoException();
                return true;
            case 2:
                if (i != 1) {
                    return false;
                }
                um5 T = gt7.T(parcel.readStrongBinder());
                sod.a(parcel);
                ((o52) ((ux4) obj).b).accept((Location) gt7.U(T));
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                ((j52) ((ux4) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                sod.a(parcel);
                vl5 vl5Var = (vl5) ((ux4) obj).b;
                int i2 = 2;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                vl5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                ((ce6) ((ux4) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((j52) ((ux4) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public tcd(ux4 ux4Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = ux4Var;
    }

    public tcd(ux4 ux4Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = ux4Var;
    }

    public tcd(ux4 ux4Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = ux4Var;
    }

    public tcd(ux4 ux4Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = ux4Var;
    }

    public tcd(ux4 ux4Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = ux4Var;
    }

    public tcd(r25 r25Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = r25Var;
    }
}
