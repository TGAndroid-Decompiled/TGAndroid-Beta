package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class kld extends ted {
    public final byte b = 4;
    public final Object c;

    public kld(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        int i2;
        long g;
        Object[] objArr;
        String str;
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p32 p32Var = (p32) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    }
                    int readInt = parcel.readInt();
                    awd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                hz7 hz7Var = new hz7(p32Var);
                parcel2.writeNoException();
                awd.d(parcel2, hz7Var);
                return true;
            case 1:
                aia aiaVar = (aia) obj;
                switch (i) {
                    case 1:
                        hz7 hz7Var2 = new hz7(aiaVar);
                        parcel2.writeNoException();
                        awd.d(parcel2, hz7Var2);
                        return true;
                    case 2:
                        awd.b(parcel);
                        ((af1) aiaVar).i((Bundle) awd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        awd.b(parcel);
                        ((af1) aiaVar).i((Bundle) awd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = awd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        awd.b(parcel);
                        af1 af1Var = (af1) aiaVar;
                        ynd yndVar = af1Var.e;
                        if (yndVar != null) {
                            try {
                                nnd nndVar = (nnd) yndVar;
                                Parcel R = nndVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                nndVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", ynd.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        af1 af1Var2 = (af1) aiaVar;
                        j7f.e("Must be called from the main thread.");
                        ui9 ui9Var = af1Var2.j;
                        if (ui9Var == null) {
                            g = 0;
                        } else {
                            g = ui9Var.g() - af1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        awd.b(parcel);
                        ((af1) aiaVar).k = CastDevice.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        awd.b(parcel);
                        ((af1) aiaVar).k = CastDevice.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        awd.b(parcel);
                        af1 af1Var3 = (af1) aiaVar;
                        CastDevice b2 = CastDevice.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                af1Var3.k = b2;
                                bl6 bl6Var = af1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                bl6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = af1Var3.k) != null) {
                                    awf awfVar = af1Var3.h;
                                    if (awfVar != null) {
                                        bl6 bl6Var2 = awf.v;
                                        Log.i(bl6Var2.a, bl6Var2.d("update Cast device to %s", castDevice));
                                        awfVar.o = castDevice;
                                        awfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((kxf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
            case 2:
                xmd xmdVar = (xmd) obj;
                ze1 ze1Var = xmdVar.d;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            parcel2.writeNoException();
                            parcel2.writeInt(12451000);
                            return true;
                        }
                        String str3 = xmdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = awd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                awd.b(parcel);
                jr5 f = new af1(xmdVar.a, xmdVar.b, readString, xmdVar.d, xmdVar.e, new awf(xmdVar.a, ze1Var, xmdVar.e)).f();
                parcel2.writeNoException();
                awd.d(parcel2, f);
                return true;
            case 3:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                long readLong = parcel.readLong();
                long readLong2 = parcel.readLong();
                awd.b(parcel);
                pee.a((pee) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                af1 af1Var4 = (af1) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return false;
                                }
                                parcel2.writeNoException();
                                parcel2.writeInt(12451000);
                                return true;
                            }
                            int readInt2 = parcel.readInt();
                            awd.b(parcel);
                            af1.g(af1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        awd.b(parcel);
                        sud sudVar = af1Var4.i;
                        if (sudVar != null && sudVar.G == 2) {
                            xtb b3 = ytb.b();
                            b3.a = new qgc(sudVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            sudVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    u86 u86Var = (u86) awd.a(parcel, u86.CREATOR);
                    awd.b(parcel);
                    sud sudVar2 = af1Var4.i;
                    if (sudVar2 != null && sudVar2.G == 2) {
                        xtb b4 = ytb.b();
                        b4.a = new bn9((Object) sudVar2, readString3, (Object) u86Var, (byte) 24);
                        b4.d = (char) 8406;
                        sudVar2.e(1, b4.a()).addOnCompleteListener(new m1e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                awd.b(parcel);
                sud sudVar3 = af1Var4.i;
                if (sudVar3 != null && sudVar3.G == 2) {
                    xtb b5 = ytb.b();
                    b5.a = new zrd(sudVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    sudVar3.e(1, b5.a()).addOnCompleteListener(new ajd(this, (byte) 12));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public kld(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    public kld(aia aiaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = aiaVar;
    }

    public kld(xmd xmdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = xmdVar;
    }

    public kld(pee peeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = peeVar;
    }
}
