package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class kkd extends ted {
    public final byte b = 2;
    public final Object c;

    public kkd(wl4 wl4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = wl4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        bld bldVar = null;
        sle sleVar = null;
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
                    if (queryLocalInterface instanceof bld) {
                        bldVar = (bld) queryLocalInterface;
                    } else {
                        bldVar = new ued(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                jwd.a(parcel);
                vr6 vr6Var = new vr6(bldVar);
                HashMap hashMap = ((s65) ((z55) obj).b).b;
                if (((r65) hashMap.get(vr6Var)) == null) {
                    hashMap.put(vr6Var, new r65(vr6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                wl4 wl4Var = (wl4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((vj2) wl4Var.b).p();
                } else {
                    ((vj2) wl4Var.b).p();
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
                    if (queryLocalInterface2 instanceof sle) {
                        sleVar = (sle) queryLocalInterface2;
                    } else {
                        sleVar = new ued(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                jwd.a(parcel);
                u65 u65Var = (u65) obj;
                xt4 xt4Var = new xt4(sleVar);
                mo2 mo2Var = u65Var.a;
                ?? r6 = u65Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = xt4Var;
                r6.accept(obj2);
                mo2Var.n((m7a) mo2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                jr5 T = hz7.T(parcel.readStrongBinder());
                jwd.a(parcel);
                ((c62) ((z55) obj).b).accept((Location) hz7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((w52) ((z55) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                jwd.a(parcel);
                kq5 kq5Var = (kq5) ((z55) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                kq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((wi6) ((z55) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((w52) ((z55) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public kkd(z55 z55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = z55Var;
    }

    public kkd(z55 z55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = z55Var;
    }

    public kkd(z55 z55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = z55Var;
    }

    public kkd(z55 z55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = z55Var;
    }

    public kkd(z55 z55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = z55Var;
    }

    public kkd(z55 z55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = z55Var;
    }

    public kkd(u65 u65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = u65Var;
    }
}
