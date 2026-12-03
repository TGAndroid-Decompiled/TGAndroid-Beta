package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class bhd extends lad {
    public final byte b = 3;
    public final Object c;

    public bhd(k32 k32Var) {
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
                    srd.b(parcel);
                    k32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                yv7 yv7Var = new yv7(k32Var);
                parcel2.writeNoException();
                srd.d(parcel2, yv7Var);
                return true;
            case 1:
                hea heaVar = (hea) obj;
                switch (i) {
                    case 1:
                        yv7 yv7Var2 = new yv7(heaVar);
                        parcel2.writeNoException();
                        srd.d(parcel2, yv7Var2);
                        return true;
                    case 2:
                        srd.b(parcel);
                        ((me1) heaVar).i((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        srd.b(parcel);
                        ((me1) heaVar).i((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = srd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        srd.b(parcel);
                        me1 me1Var = (me1) heaVar;
                        pjd pjdVar = me1Var.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                ejdVar.V(R, 6);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pjd.class.getSimpleName());
                            }
                            me1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        me1 me1Var2 = (me1) heaVar;
                        u2f.e("Must be called from the main thread.");
                        ef9 ef9Var = me1Var2.j;
                        if (ef9Var == null) {
                            g = 0;
                        } else {
                            g = ef9Var.g() - me1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        srd.b(parcel);
                        ((me1) heaVar).k = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        srd.b(parcel);
                        ((me1) heaVar).k = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        srd.b(parcel);
                        me1 me1Var3 = (me1) heaVar;
                        CastDevice b2 = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(me1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = me1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                me1Var3.k = b2;
                                ii6 ii6Var = me1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ii6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = me1Var3.k) != null) {
                                    rrf rrfVar = me1Var3.h;
                                    if (rrfVar != null) {
                                        ii6 ii6Var2 = rrf.v;
                                        Log.i(ii6Var2.a, ii6Var2.d("update Cast device to %s", castDevice));
                                        rrfVar.o = castDevice;
                                        rrfVar.b();
                                    }
                                    Iterator it = new HashSet(me1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((btf) it.next()).getClass();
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
                oid oidVar = (oid) obj;
                le1 le1Var = oidVar.d;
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
                        String str3 = oidVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = le1Var.e;
                    parcel2.writeNoException();
                    int i4 = srd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                srd.b(parcel);
                uo5 f = new me1(oidVar.a, oidVar.b, readString, oidVar.d, oidVar.e, new rrf(oidVar.a, le1Var, oidVar.e)).f();
                parcel2.writeNoException();
                srd.d(parcel2, f);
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
                srd.b(parcel);
                gae.a((gae) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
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
                            srd.b(parcel);
                            me1.g(me1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        srd.b(parcel);
                        kqd kqdVar = me1Var4.i;
                        if (kqdVar != null && kqdVar.G == 2) {
                            spb b3 = tpb.b();
                            b3.a = new pib(kqdVar, readString2, false, (byte) 16);
                            b3.d = (char) 8409;
                            kqdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    b66 b66Var = (b66) srd.a(parcel, b66.CREATOR);
                    srd.b(parcel);
                    kqd kqdVar2 = me1Var4.i;
                    if (kqdVar2 != null && kqdVar2.G == 2) {
                        spb b4 = tpb.b();
                        b4.a = new xs9(kqdVar2, readString3, b66Var, (byte) 22);
                        b4.d = (char) 8406;
                        kqdVar2.e(1, b4.a()).addOnCompleteListener(new wed(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                srd.b(parcel);
                kqd kqdVar3 = me1Var4.i;
                if (kqdVar3 != null && kqdVar3.G == 2) {
                    spb b5 = tpb.b();
                    b5.a = new qnd(kqdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    kqdVar3.e(1, b5.a()).addOnCompleteListener(new mhe(this, (byte) 5));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public bhd(me1 me1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = me1Var;
    }

    public bhd(hea heaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = heaVar;
    }

    public bhd(oid oidVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = oidVar;
    }

    public bhd(gae gaeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = gaeVar;
    }
}
