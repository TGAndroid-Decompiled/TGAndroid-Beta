package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class mld extends ved {
    public final byte b = 4;
    public final Object c;

    public mld(p32 p32Var) {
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
                    cwd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                iz7 iz7Var = new iz7(p32Var);
                parcel2.writeNoException();
                cwd.d(parcel2, iz7Var);
                return true;
            case 1:
                bia biaVar = (bia) obj;
                switch (i) {
                    case 1:
                        iz7 iz7Var2 = new iz7(biaVar);
                        parcel2.writeNoException();
                        cwd.d(parcel2, iz7Var2);
                        return true;
                    case 2:
                        cwd.b(parcel);
                        ((af1) biaVar).i((Bundle) cwd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        cwd.b(parcel);
                        ((af1) biaVar).i((Bundle) cwd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = cwd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        cwd.b(parcel);
                        af1 af1Var = (af1) biaVar;
                        aod aodVar = af1Var.e;
                        if (aodVar != null) {
                            try {
                                pnd pndVar = (pnd) aodVar;
                                Parcel R = pndVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                pndVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", aod.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        af1 af1Var2 = (af1) biaVar;
                        l7f.e("Must be called from the main thread.");
                        vi9 vi9Var = af1Var2.j;
                        if (vi9Var == null) {
                            g = 0;
                        } else {
                            g = vi9Var.g() - af1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        cwd.b(parcel);
                        ((af1) biaVar).k = CastDevice.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        cwd.b(parcel);
                        ((af1) biaVar).k = CastDevice.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        cwd.b(parcel);
                        af1 af1Var3 = (af1) biaVar;
                        CastDevice b2 = CastDevice.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                af1Var3.k = b2;
                                cl6 cl6Var = af1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                cl6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = af1Var3.k) != null) {
                                    cwf cwfVar = af1Var3.h;
                                    if (cwfVar != null) {
                                        cl6 cl6Var2 = cwf.v;
                                        Log.i(cl6Var2.a, cl6Var2.d("update Cast device to %s", castDevice));
                                        cwfVar.o = castDevice;
                                        cwfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((mxf) it.next()).getClass();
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
                zmd zmdVar = (zmd) obj;
                ze1 ze1Var = zmdVar.d;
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
                        String str3 = zmdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = cwd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                cwd.b(parcel);
                kr5 f = new af1(zmdVar.a, zmdVar.b, readString, zmdVar.d, zmdVar.e, new cwf(zmdVar.a, ze1Var, zmdVar.e)).f();
                parcel2.writeNoException();
                cwd.d(parcel2, f);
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
                cwd.b(parcel);
                ree.a((ree) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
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
                            cwd.b(parcel);
                            af1.g(af1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        cwd.b(parcel);
                        uud uudVar = af1Var4.i;
                        if (uudVar != null && uudVar.G == 2) {
                            aub b3 = bub.b();
                            b3.a = new sgc(uudVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            uudVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    v86 v86Var = (v86) cwd.a(parcel, v86.CREATOR);
                    cwd.b(parcel);
                    uud uudVar2 = af1Var4.i;
                    if (uudVar2 != null && uudVar2.G == 2) {
                        aub b4 = bub.b();
                        b4.a = new cn9((Object) uudVar2, readString3, (Object) v86Var, (byte) 24);
                        b4.d = (char) 8406;
                        uudVar2.e(1, b4.a()).addOnCompleteListener(new o1e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                cwd.b(parcel);
                uud uudVar3 = af1Var4.i;
                if (uudVar3 != null && uudVar3.G == 2) {
                    aub b5 = bub.b();
                    b5.a = new bsd(uudVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    uudVar3.e(1, b5.a()).addOnCompleteListener(new cjd(this, (byte) 12));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public mld(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    public mld(bia biaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = biaVar;
    }

    public mld(zmd zmdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = zmdVar;
    }

    public mld(ree reeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = reeVar;
    }
}
