package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class bld extends ked {
    public final byte b = 4;
    public final Object c;

    public bld(p32 p32Var) {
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
                    qvd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                ez7 ez7Var = new ez7(p32Var);
                parcel2.writeNoException();
                qvd.d(parcel2, ez7Var);
                return true;
            case 1:
                xha xhaVar = (xha) obj;
                switch (i) {
                    case 1:
                        ez7 ez7Var2 = new ez7(xhaVar);
                        parcel2.writeNoException();
                        qvd.d(parcel2, ez7Var2);
                        return true;
                    case 2:
                        qvd.b(parcel);
                        ((af1) xhaVar).i((Bundle) qvd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        qvd.b(parcel);
                        ((af1) xhaVar).i((Bundle) qvd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = qvd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        qvd.b(parcel);
                        af1 af1Var = (af1) xhaVar;
                        pnd pndVar = af1Var.e;
                        if (pndVar != null) {
                            try {
                                end endVar = (end) pndVar;
                                Parcel R = endVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                endVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pnd.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        af1 af1Var2 = (af1) xhaVar;
                        z6f.e("Must be called from the main thread.");
                        ri9 ri9Var = af1Var2.j;
                        if (ri9Var == null) {
                            g = 0;
                        } else {
                            g = ri9Var.g() - af1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        qvd.b(parcel);
                        ((af1) xhaVar).k = CastDevice.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        qvd.b(parcel);
                        ((af1) xhaVar).k = CastDevice.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        qvd.b(parcel);
                        af1 af1Var3 = (af1) xhaVar;
                        CastDevice b2 = CastDevice.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                af1Var3.k = b2;
                                zk6 zk6Var = af1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                zk6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = af1Var3.k) != null) {
                                    qvf qvfVar = af1Var3.h;
                                    if (qvfVar != null) {
                                        zk6 zk6Var2 = qvf.v;
                                        Log.i(zk6Var2.a, zk6Var2.d("update Cast device to %s", castDevice));
                                        qvfVar.o = castDevice;
                                        qvfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((axf) it.next()).getClass();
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
                omd omdVar = (omd) obj;
                ze1 ze1Var = omdVar.d;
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
                        String str3 = omdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = qvd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                qvd.b(parcel);
                hr5 f = new af1(omdVar.a, omdVar.b, readString, omdVar.d, omdVar.e, new qvf(omdVar.a, ze1Var, omdVar.e)).f();
                parcel2.writeNoException();
                qvd.d(parcel2, f);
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
                qvd.b(parcel);
                fee.a((fee) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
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
                            qvd.b(parcel);
                            af1.g(af1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        qvd.b(parcel);
                        iud iudVar = af1Var4.i;
                        if (iudVar != null && iudVar.G == 2) {
                            qtb b3 = rtb.b();
                            b3.a = new bza(iudVar, readString2, (byte) 18);
                            b3.d = (char) 8409;
                            iudVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    s86 s86Var = (s86) qvd.a(parcel, s86.CREATOR);
                    qvd.b(parcel);
                    iud iudVar2 = af1Var4.i;
                    if (iudVar2 != null && iudVar2.G == 2) {
                        qtb b4 = rtb.b();
                        b4.a = new ym9((Object) iudVar2, readString3, (Object) s86Var, (byte) 24);
                        b4.d = (char) 8406;
                        iudVar2.e(1, b4.a()).addOnCompleteListener(new c1e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                qvd.b(parcel);
                iud iudVar3 = af1Var4.i;
                if (iudVar3 != null && iudVar3.G == 2) {
                    qtb b5 = rtb.b();
                    b5.a = new prd(iudVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    iudVar3.e(1, b5.a()).addOnCompleteListener(new rid(this, (byte) 12));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public bld(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    public bld(xha xhaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = xhaVar;
    }

    public bld(omd omdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = omdVar;
    }

    public bld(fee feeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = feeVar;
    }
}
