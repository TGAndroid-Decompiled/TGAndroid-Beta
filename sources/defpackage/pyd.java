package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class pyd extends xrd {
    public final byte b = 0;
    public final Object c;

    public pyd(b02 b02Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = b02Var;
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
                b02 b02Var = (b02) obj;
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
                    a9e.b(parcel);
                    b02Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                a78 a78Var = new a78(b02Var);
                parcel2.writeNoException();
                a9e.d(parcel2, a78Var);
                return true;
            case 1:
                rra rraVar = (rra) obj;
                switch (i) {
                    case 1:
                        a78 a78Var2 = new a78(rraVar);
                        parcel2.writeNoException();
                        a9e.d(parcel2, a78Var2);
                        return true;
                    case 2:
                        a9e.b(parcel);
                        ((rg1) rraVar).i((Bundle) a9e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        a9e.b(parcel);
                        ((rg1) rraVar).i((Bundle) a9e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = a9e.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        a9e.b(parcel);
                        rg1 rg1Var = (rg1) rraVar;
                        a1e a1eVar = rg1Var.e;
                        if (a1eVar != null) {
                            try {
                                p0e p0eVar = (p0e) a1eVar;
                                Parcel R = p0eVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                p0eVar.V(R, 6);
                            } catch (RemoteException e) {
                                rg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", a1e.class.getSimpleName());
                            }
                            rg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        rg1 rg1Var2 = (rg1) rraVar;
                        zkf.e("Must be called from the main thread.");
                        lr9 lr9Var = rg1Var2.j;
                        if (lr9Var == null) {
                            g = 0;
                        } else {
                            g = lr9Var.g() - rg1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        a9e.b(parcel);
                        ((rg1) rraVar).k = CastDevice.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        a9e.b(parcel);
                        ((rg1) rraVar).k = CastDevice.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        a9e.b(parcel);
                        rg1 rg1Var3 = (rg1) rraVar;
                        CastDevice b2 = CastDevice.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(rg1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = rg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                rg1Var3.k = b2;
                                sr6 sr6Var = rg1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                sr6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = rg1Var3.k) != null) {
                                    w8g w8gVar = rg1Var3.h;
                                    if (w8gVar != null) {
                                        sr6 sr6Var2 = w8g.v;
                                        Log.i(sr6Var2.a, sr6Var2.d("update Cast device to %s", castDevice));
                                        w8gVar.o = castDevice;
                                        w8gVar.b();
                                    }
                                    Iterator it = new HashSet(rg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((gag) it.next()).getClass();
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
                zzd zzdVar = (zzd) obj;
                qg1 qg1Var = zzdVar.d;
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
                        String str3 = zzdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = qg1Var.e;
                    parcel2.writeNoException();
                    int i4 = a9e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                a9e.b(parcel);
                lx5 f = new rg1(zzdVar.a, zzdVar.b, readString, zzdVar.d, zzdVar.e, new w8g(zzdVar.a, qg1Var, zzdVar.e)).f();
                parcel2.writeNoException();
                a9e.d(parcel2, f);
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
                a9e.b(parcel);
                ore.a((ore) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                rg1 rg1Var4 = (rg1) obj;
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
                            a9e.b(parcel);
                            rg1.g(rg1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        a9e.b(parcel);
                        r7e r7eVar = rg1Var4.i;
                        if (r7eVar != null && r7eVar.G == 2) {
                            f4c b3 = g4c.b();
                            b3.a = new s8b(r7eVar, readString2, (byte) 19);
                            b3.d = (char) 8409;
                            r7eVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    kf6 kf6Var = (kf6) a9e.a(parcel, kf6.CREATOR);
                    a9e.b(parcel);
                    r7e r7eVar2 = rg1Var4.i;
                    if (r7eVar2 != null && r7eVar2.G == 2) {
                        f4c b4 = g4c.b();
                        b4.a = new xh8(r7eVar2, readString3, kf6Var, false, (byte) 28);
                        b4.d = (char) 8406;
                        r7eVar2.e(1, b4.a()).addOnCompleteListener(new tld(this, (byte) 13));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                a9e.b(parcel);
                r7e r7eVar3 = rg1Var4.i;
                if (r7eVar3 != null && r7eVar3.G == 2) {
                    f4c b5 = g4c.b();
                    b5.a = new y4e(r7eVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    r7eVar3.e(1, b5.a()).addOnCompleteListener(new jxd(this, (byte) 11));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public pyd(rg1 rg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = rg1Var;
    }

    public pyd(rra rraVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = rraVar;
    }

    public pyd(zzd zzdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = zzdVar;
    }

    public pyd(ore oreVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = oreVar;
    }
}
