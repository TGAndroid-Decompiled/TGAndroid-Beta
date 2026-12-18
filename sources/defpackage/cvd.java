package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class cvd extends jpd {
    public final byte b = 1;
    public final Object c;

    public cvd(hn4 hn4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = hn4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        svd svdVar = null;
        cwe cweVar = null;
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
                    if (queryLocalInterface instanceof svd) {
                        svdVar = (svd) queryLocalInterface;
                    } else {
                        svdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                u6e.a(parcel);
                sx6 sx6Var = new sx6(svdVar);
                HashMap hashMap = ((jb5) ((qa5) obj).b).b;
                if (((ib5) hashMap.get(sx6Var)) == null) {
                    hashMap.put(sx6Var, new ib5(sx6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                hn4 hn4Var = (hn4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((o97) hn4Var.b).D();
                } else {
                    ((o97) hn4Var.b).D();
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
                    if (queryLocalInterface2 instanceof cwe) {
                        cweVar = (cwe) queryLocalInterface2;
                    } else {
                        cweVar = new kpd(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                u6e.a(parcel);
                lb5 lb5Var = (lb5) obj;
                lu4 lu4Var = new lu4(cweVar);
                pp2 pp2Var = lb5Var.a;
                ?? r6 = lb5Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = lu4Var;
                r6.accept(obj2);
                pp2Var.m((gfa) pp2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                ew5 T = l58.T(parcel.readStrongBinder());
                u6e.a(parcel);
                ((e72) ((qa5) obj).b).accept((Location) l58.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((y62) ((qa5) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                u6e.a(parcel);
                fv5 fv5Var = (fv5) ((qa5) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                fv5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((eo6) ((qa5) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((y62) ((qa5) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public cvd(qa5 qa5Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(qa5 qa5Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(qa5 qa5Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(qa5 qa5Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(qa5 qa5Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(qa5 qa5Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = qa5Var;
    }

    public cvd(lb5 lb5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = lb5Var;
    }
}
