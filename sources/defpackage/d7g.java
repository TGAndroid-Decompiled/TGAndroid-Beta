package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class d7g extends n1g {
    public final byte b = 2;
    public final Object c;

    public d7g(mk4 mk4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = mk4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        t7g t7gVar = null;
        e8h e8hVar = null;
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
                    if (queryLocalInterface instanceof t7g) {
                        t7gVar = (t7g) queryLocalInterface;
                    } else {
                        t7gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                yig.a(parcel);
                xr6 xr6Var = new xr6(t7gVar);
                HashMap hashMap = ((j85) ((s15) obj).b).b;
                if (((i85) hashMap.get(xr6Var)) == null) {
                    hashMap.put(xr6Var, new i85(xr6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                mk4 mk4Var = (mk4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((v37) mk4Var.a).v();
                } else {
                    ((v37) mk4Var.a).v();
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
                    if (queryLocalInterface2 instanceof e8h) {
                        e8hVar = (e8h) queryLocalInterface2;
                    } else {
                        e8hVar = new o1g(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                yig.a(parcel);
                l85 l85Var = (l85) obj;
                jf4 jf4Var = new jf4(e8hVar);
                un2 un2Var = l85Var.a;
                ?? r6 = l85Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = jf4Var;
                r6.accept(obj2);
                un2Var.n((u6a) un2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                nr5 T = oz7.T(parcel.readStrongBinder());
                yig.a(parcel);
                ((u52) ((s15) obj).b).accept((Location) oz7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((o52) ((s15) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                yig.a(parcel);
                oq5 oq5Var = (oq5) ((s15) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                oq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((aj6) ((s15) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((o52) ((s15) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public d7g(s15 s15Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = s15Var;
    }

    public d7g(s15 s15Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = s15Var;
    }

    public d7g(s15 s15Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = s15Var;
    }

    public d7g(s15 s15Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = s15Var;
    }

    public d7g(s15 s15Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = s15Var;
    }

    public d7g(s15 s15Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = s15Var;
    }

    public d7g(l85 l85Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = l85Var;
    }
}
