package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class chd extends mad {
    public final byte b = 3;
    public final Object c;

    public chd(k32 k32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = k32Var;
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
                k32 k32Var = (k32) obj;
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
                    trd.b(parcel);
                    k32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                zv7 zv7Var = new zv7(k32Var);
                parcel2.writeNoException();
                trd.d(parcel2, zv7Var);
                return true;
            case 1:
                iea ieaVar = (iea) obj;
                switch (i) {
                    case 1:
                        zv7 zv7Var2 = new zv7(ieaVar);
                        parcel2.writeNoException();
                        trd.d(parcel2, zv7Var2);
                        return true;
                    case 2:
                        trd.b(parcel);
                        ((me1) ieaVar).i((Bundle) trd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        trd.b(parcel);
                        ((me1) ieaVar).i((Bundle) trd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = trd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        trd.b(parcel);
                        me1 me1Var = (me1) ieaVar;
                        qjd qjdVar = me1Var.e;
                        if (qjdVar != null) {
                            try {
                                fjd fjdVar = (fjd) qjdVar;
                                Parcel R = fjdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                fjdVar.V(R, 6);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", qjd.class.getSimpleName());
                            }
                            me1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        me1 me1Var2 = (me1) ieaVar;
                        v2f.e("Must be called from the main thread.");
                        ff9 ff9Var = me1Var2.j;
                        if (ff9Var == null) {
                            g = 0;
                        } else {
                            g = ff9Var.g() - me1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        trd.b(parcel);
                        ((me1) ieaVar).k = CastDevice.b((Bundle) trd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        trd.b(parcel);
                        ((me1) ieaVar).k = CastDevice.b((Bundle) trd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        trd.b(parcel);
                        me1 me1Var3 = (me1) ieaVar;
                        CastDevice b2 = CastDevice.b((Bundle) trd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(me1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = me1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                me1Var3.k = b2;
                                ji6 ji6Var = me1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ji6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = me1Var3.k) != null) {
                                    srf srfVar = me1Var3.h;
                                    if (srfVar != null) {
                                        ji6 ji6Var2 = srf.v;
                                        Log.i(ji6Var2.a, ji6Var2.d("update Cast device to %s", castDevice));
                                        srfVar.o = castDevice;
                                        srfVar.b();
                                    }
                                    Iterator it = new HashSet(me1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ctf) it.next()).getClass();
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
                pid pidVar = (pid) obj;
                le1 le1Var = pidVar.d;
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
                        String str3 = pidVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = le1Var.e;
                    parcel2.writeNoException();
                    int i4 = trd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                trd.b(parcel);
                vo5 f = new me1(pidVar.a, pidVar.b, readString, pidVar.d, pidVar.e, new srf(pidVar.a, le1Var, pidVar.e)).f();
                parcel2.writeNoException();
                trd.d(parcel2, f);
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
                trd.b(parcel);
                hae.a((hae) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                me1 me1Var4 = (me1) obj;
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
                            trd.b(parcel);
                            me1.g(me1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        trd.b(parcel);
                        lqd lqdVar = me1Var4.i;
                        if (lqdVar != null && lqdVar.G == 2) {
                            tpb b3 = upb.b();
                            b3.a = new qib(lqdVar, readString2, false, (byte) 16);
                            b3.d = (char) 8409;
                            lqdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    c66 c66Var = (c66) trd.a(parcel, c66.CREATOR);
                    trd.b(parcel);
                    lqd lqdVar2 = me1Var4.i;
                    if (lqdVar2 != null && lqdVar2.G == 2) {
                        tpb b4 = upb.b();
                        b4.a = new ys9(lqdVar2, readString3, c66Var, (byte) 22);
                        b4.d = (char) 8406;
                        lqdVar2.e(1, b4.a()).addOnCompleteListener(new xed(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                trd.b(parcel);
                lqd lqdVar3 = me1Var4.i;
                if (lqdVar3 != null && lqdVar3.G == 2) {
                    tpb b5 = upb.b();
                    b5.a = new rnd(lqdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    lqdVar3.e(1, b5.a()).addOnCompleteListener(new nhe(this, (byte) 5));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public chd(me1 me1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = me1Var;
    }

    public chd(iea ieaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ieaVar;
    }

    public chd(pid pidVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = pidVar;
    }

    public chd(hae haeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = haeVar;
    }
}
