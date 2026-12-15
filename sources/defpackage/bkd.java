package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class bkd extends ked {
    public final byte b = 2;
    public final Object c;

    public bkd(ul4 ul4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = ul4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        skd skdVar = null;
        ile ileVar = null;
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
                    if (queryLocalInterface instanceof skd) {
                        skdVar = (skd) queryLocalInterface;
                    } else {
                        skdVar = new led(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                zvd.a(parcel);
                tr6 tr6Var = new tr6(skdVar);
                HashMap hashMap = ((q65) ((x55) obj).b).b;
                if (((p65) hashMap.get(tr6Var)) == null) {
                    hashMap.put(tr6Var, new p65(tr6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                ul4 ul4Var = (ul4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((vj2) ul4Var.b).p();
                } else {
                    ((vj2) ul4Var.b).p();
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
                    if (queryLocalInterface2 instanceof ile) {
                        ileVar = (ile) queryLocalInterface2;
                    } else {
                        ileVar = new led(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                zvd.a(parcel);
                s65 s65Var = (s65) obj;
                vt4 vt4Var = new vt4(ileVar);
                mo2 mo2Var = s65Var.a;
                ?? r6 = s65Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = vt4Var;
                r6.accept(obj2);
                mo2Var.n((j7a) mo2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                hr5 T = ez7.T(parcel.readStrongBinder());
                zvd.a(parcel);
                ((c62) ((x55) obj).b).accept((Location) ez7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((w52) ((x55) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                zvd.a(parcel);
                iq5 iq5Var = (iq5) ((x55) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                iq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((ui6) ((x55) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((w52) ((x55) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public bkd(x55 x55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = x55Var;
    }

    public bkd(x55 x55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = x55Var;
    }

    public bkd(x55 x55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = x55Var;
    }

    public bkd(x55 x55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = x55Var;
    }

    public bkd(x55 x55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = x55Var;
    }

    public bkd(x55 x55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = x55Var;
    }

    public bkd(s65 s65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = s65Var;
    }
}
