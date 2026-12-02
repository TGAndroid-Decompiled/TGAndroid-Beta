package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class cgd extends mad {
    public final byte b = 1;
    public final Object c;

    public cgd(co4 co4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = co4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        tgd tgdVar = null;
        jhe jheVar = null;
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
                    if (queryLocalInterface instanceof tgd) {
                        tgdVar = (tgd) queryLocalInterface;
                    } else {
                        tgdVar = new nad(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                csd.a(parcel);
                cp6 cp6Var = new cp6(tgdVar);
                HashMap hashMap = ((h45) ((o35) obj).b).b;
                if (((g45) hashMap.get(cp6Var)) == null) {
                    hashMap.put(cp6Var, new g45(cp6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                co4 co4Var = (co4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((aj2) co4Var.b).w();
                } else {
                    ((aj2) co4Var.b).w();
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
                    if (queryLocalInterface2 instanceof jhe) {
                        jheVar = (jhe) queryLocalInterface2;
                    } else {
                        jheVar = new nad(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                csd.a(parcel);
                j45 j45Var = (j45) obj;
                tp4 tp4Var = new tp4(jheVar);
                rn2 rn2Var = j45Var.a;
                ?? r6 = j45Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = tp4Var;
                r6.accept(obj2);
                rn2Var.m((eu) rn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                vo5 T = zv7.T(parcel.readStrongBinder());
                csd.a(parcel);
                ((w52) ((o35) obj).b).accept((Location) zv7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((r52) ((o35) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                csd.a(parcel);
                wn5 wn5Var = (wn5) ((o35) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                wn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((eg6) ((o35) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((r52) ((o35) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public cgd(o35 o35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = o35Var;
    }

    public cgd(o35 o35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = o35Var;
    }

    public cgd(o35 o35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = o35Var;
    }

    public cgd(o35 o35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = o35Var;
    }

    public cgd(o35 o35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = o35Var;
    }

    public cgd(o35 o35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = o35Var;
    }

    public cgd(j45 j45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = j45Var;
    }
}
