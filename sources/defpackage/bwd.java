package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class bwd extends jpd {
    public final byte b = 1;
    public final Object c;

    public bwd(dz1 dz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = dz1Var;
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
                dz1 dz1Var = (dz1) obj;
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
                    l6e.b(parcel);
                    dz1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                l58 l58Var = new l58(dz1Var);
                parcel2.writeNoException();
                l6e.d(parcel2, l58Var);
                return true;
            case 1:
                aqa aqaVar = (aqa) obj;
                switch (i) {
                    case 1:
                        l58 l58Var2 = new l58(aqaVar);
                        parcel2.writeNoException();
                        l6e.d(parcel2, l58Var2);
                        return true;
                    case 2:
                        l6e.b(parcel);
                        ((rf1) aqaVar).i((Bundle) l6e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        l6e.b(parcel);
                        ((rf1) aqaVar).i((Bundle) l6e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = l6e.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        l6e.b(parcel);
                        rf1 rf1Var = (rf1) aqaVar;
                        myd mydVar = rf1Var.e;
                        if (mydVar != null) {
                            try {
                                byd bydVar = (byd) mydVar;
                                Parcel R = bydVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                bydVar.V(R, 6);
                            } catch (RemoteException e) {
                                rf1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", myd.class.getSimpleName());
                            }
                            rf1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        rf1 rf1Var2 = (rf1) aqaVar;
                        mif.e("Must be called from the main thread.");
                        tp9 tp9Var = rf1Var2.j;
                        if (tp9Var == null) {
                            g = 0;
                        } else {
                            g = tp9Var.g() - rf1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        l6e.b(parcel);
                        ((rf1) aqaVar).k = CastDevice.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        l6e.b(parcel);
                        ((rf1) aqaVar).k = CastDevice.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        l6e.b(parcel);
                        rf1 rf1Var3 = (rf1) aqaVar;
                        CastDevice b2 = CastDevice.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(rf1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = rf1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                rf1Var3.k = b2;
                                jq6 jq6Var = rf1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                jq6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = rf1Var3.k) != null) {
                                    k6g k6gVar = rf1Var3.h;
                                    if (k6gVar != null) {
                                        jq6 jq6Var2 = k6g.v;
                                        Log.i(jq6Var2.a, jq6Var2.d("update Cast device to %s", castDevice));
                                        k6gVar.o = castDevice;
                                        k6gVar.b();
                                    }
                                    Iterator it = new HashSet(rf1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((u7g) it.next()).getClass();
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
                lxd lxdVar = (lxd) obj;
                qf1 qf1Var = lxdVar.d;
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
                        String str3 = lxdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = qf1Var.e;
                    parcel2.writeNoException();
                    int i4 = l6e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                l6e.b(parcel);
                ew5 f = new rf1(lxdVar.a, lxdVar.b, readString, lxdVar.d, lxdVar.e, new k6g(lxdVar.a, qf1Var, lxdVar.e)).f();
                parcel2.writeNoException();
                l6e.d(parcel2, f);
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
                l6e.b(parcel);
                zoe.a((zoe) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                rf1 rf1Var4 = (rf1) obj;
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
                            l6e.b(parcel);
                            rf1.g(rf1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        l6e.b(parcel);
                        c5e c5eVar = rf1Var4.i;
                        if (c5eVar != null && c5eVar.G == 2) {
                            e2c b3 = f2c.b();
                            b3.a = new iga(c5eVar, readString2, (byte) 22);
                            b3.d = (char) 8409;
                            c5eVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    be6 be6Var = (be6) l6e.a(parcel, be6.CREATOR);
                    l6e.b(parcel);
                    c5e c5eVar2 = rf1Var4.i;
                    if (c5eVar2 != null && c5eVar2.G == 2) {
                        e2c b4 = f2c.b();
                        b4.a = new e29(c5eVar2, readString3, be6Var, false, (byte) 28);
                        b4.d = (char) 8406;
                        c5eVar2.e(1, b4.a()).addOnCompleteListener(new hue(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                l6e.b(parcel);
                c5e c5eVar3 = rf1Var4.i;
                if (c5eVar3 != null && c5eVar3.G == 2) {
                    e2c b5 = f2c.b();
                    b5.a = new k2e(c5eVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    c5eVar3.e(1, b5.a()).addOnCompleteListener(new zzb(this, (byte) 21));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public bwd(rf1 rf1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = rf1Var;
    }

    public bwd(aqa aqaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = aqaVar;
    }

    public bwd(lxd lxdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = lxdVar;
    }

    public bwd(zoe zoeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = zoeVar;
    }
}
