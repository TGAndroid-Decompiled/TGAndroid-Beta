package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class hdd extends r6d {
    public final byte b = 0;
    public final Object c;

    public hdd(h22 h22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = h22Var;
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
                h22 h22Var = (h22) obj;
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
                    xnd.b(parcel);
                    h22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                ws7 ws7Var = new ws7(h22Var);
                parcel2.writeNoException();
                xnd.d(parcel2, ws7Var);
                return true;
            case 1:
                iba ibaVar = (iba) obj;
                switch (i) {
                    case 1:
                        ws7 ws7Var2 = new ws7(ibaVar);
                        parcel2.writeNoException();
                        xnd.d(parcel2, ws7Var2);
                        return true;
                    case 2:
                        xnd.b(parcel);
                        ((od1) ibaVar).i((Bundle) xnd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        xnd.b(parcel);
                        ((od1) ibaVar).i((Bundle) xnd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = xnd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        xnd.b(parcel);
                        od1 od1Var = (od1) ibaVar;
                        vfd vfdVar = od1Var.e;
                        if (vfdVar != null) {
                            try {
                                kfd kfdVar = (kfd) vfdVar;
                                Parcel R = kfdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                kfdVar.V(R, 6);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", vfd.class.getSimpleName());
                            }
                            od1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        od1 od1Var2 = (od1) ibaVar;
                        vye.e("Must be called from the main thread.");
                        dc9 dc9Var = od1Var2.j;
                        if (dc9Var == null) {
                            g = 0;
                        } else {
                            g = dc9Var.g() - od1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        xnd.b(parcel);
                        ((od1) ibaVar).k = CastDevice.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        xnd.b(parcel);
                        ((od1) ibaVar).k = CastDevice.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        xnd.b(parcel);
                        od1 od1Var3 = (od1) ibaVar;
                        CastDevice b2 = CastDevice.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(od1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = od1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                od1Var3.k = b2;
                                mf6 mf6Var = od1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                mf6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = od1Var3.k) != null) {
                                    xnf xnfVar = od1Var3.h;
                                    if (xnfVar != null) {
                                        mf6 mf6Var2 = xnf.v;
                                        Log.i(mf6Var2.a, mf6Var2.d("update Cast device to %s", castDevice));
                                        xnfVar.o = castDevice;
                                        xnfVar.b();
                                    }
                                    Iterator it = new HashSet(od1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((hpf) it.next()).getClass();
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
                ued uedVar = (ued) obj;
                nd1 nd1Var = uedVar.d;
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
                        String str3 = uedVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = nd1Var.e;
                    parcel2.writeNoException();
                    int i4 = xnd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                xnd.b(parcel);
                zl5 f = new od1(uedVar.a, uedVar.b, readString, uedVar.d, uedVar.e, new xnf(uedVar.a, nd1Var, uedVar.e)).f();
                parcel2.writeNoException();
                xnd.d(parcel2, f);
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
                xnd.b(parcel);
                l6e.a((l6e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                od1 od1Var4 = (od1) obj;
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
                            xnd.b(parcel);
                            od1.g(od1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        xnd.b(parcel);
                        omd omdVar = od1Var4.i;
                        if (omdVar != null && omdVar.G == 2) {
                            lmb b3 = mmb.b();
                            b3.a = new qkc(omdVar, readString2, false, (byte) 12);
                            b3.d = (char) 8409;
                            omdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    h36 h36Var = (h36) xnd.a(parcel, h36.CREATOR);
                    xnd.b(parcel);
                    omd omdVar2 = od1Var4.i;
                    if (omdVar2 != null && omdVar2.G == 2) {
                        lmb b4 = mmb.b();
                        b4.a = new uq9(omdVar2, readString3, h36Var, (byte) 21);
                        b4.d = (char) 8406;
                        omdVar2.e(1, b4.a()).addOnCompleteListener(new ude(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                xnd.b(parcel);
                omd omdVar3 = od1Var4.i;
                if (omdVar3 != null && omdVar3.G == 2) {
                    lmb b5 = mmb.b();
                    b5.a = new vjd(omdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    omdVar3.e(1, b5.a()).addOnCompleteListener(new rde(this, (byte) 5));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public hdd(od1 od1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = od1Var;
    }

    public hdd(iba ibaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ibaVar;
    }

    public hdd(ued uedVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = uedVar;
    }

    public hdd(l6e l6eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = l6eVar;
    }
}
