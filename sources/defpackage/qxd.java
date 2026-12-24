package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class qxd extends xrd {
    public final byte b = 0;
    public final Object c;

    public qxd(lo4 lo4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = lo4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        gyd gydVar = null;
        qye qyeVar = null;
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
                    if (queryLocalInterface instanceof gyd) {
                        gydVar = (gyd) queryLocalInterface;
                    } else {
                        gydVar = new yrd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                j9e.a(parcel);
                cz6 cz6Var = new cz6(gydVar);
                HashMap hashMap = ((sc5) ((g75) obj).b).b;
                if (((rc5) hashMap.get(cz6Var)) == null) {
                    hashMap.put(cz6Var, new rc5(cz6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                lo4 lo4Var = (lo4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((bm2) lo4Var.b).P();
                } else {
                    ((bm2) lo4Var.b).P();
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
                    if (queryLocalInterface2 instanceof qye) {
                        qyeVar = (qye) queryLocalInterface2;
                    } else {
                        qyeVar = new yrd(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                j9e.a(parcel);
                uc5 uc5Var = (uc5) obj;
                ct4 ct4Var = new ct4(qyeVar);
                rq2 rq2Var = uc5Var.a;
                ?? r6 = uc5Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = ct4Var;
                r6.accept(obj2);
                rq2Var.k((wga) rq2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                lx5 T = a78.T(parcel.readStrongBinder());
                j9e.a(parcel);
                ((b82) ((g75) obj).b).accept((Location) a78.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((v72) ((g75) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                j9e.a(parcel);
                mw5 mw5Var = (mw5) ((g75) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                mw5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((np6) ((g75) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((v72) ((g75) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public qxd(g75 g75Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = g75Var;
    }

    public qxd(g75 g75Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = g75Var;
    }

    public qxd(g75 g75Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = g75Var;
    }

    public qxd(g75 g75Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = g75Var;
    }

    public qxd(g75 g75Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = g75Var;
    }

    public qxd(g75 g75Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = g75Var;
    }

    public qxd(uc5 uc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = uc5Var;
    }
}
