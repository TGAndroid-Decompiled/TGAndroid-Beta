package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class tdd extends d7d {
    public final byte b = 0;
    public final Object c;

    public tdd(d32 d32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = d32Var;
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
                d32 d32Var = (d32) obj;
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
                    jod.b(parcel);
                    d32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                gt7 gt7Var = new gt7(d32Var);
                parcel2.writeNoException();
                jod.d(parcel2, gt7Var);
                return true;
            case 1:
                oba obaVar = (oba) obj;
                switch (i) {
                    case 1:
                        gt7 gt7Var2 = new gt7(obaVar);
                        parcel2.writeNoException();
                        jod.d(parcel2, gt7Var2);
                        return true;
                    case 2:
                        jod.b(parcel);
                        ((ne1) obaVar).i((Bundle) jod.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        jod.b(parcel);
                        ((ne1) obaVar).i((Bundle) jod.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = jod.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jod.b(parcel);
                        ne1 ne1Var = (ne1) obaVar;
                        hgd hgdVar = ne1Var.e;
                        if (hgdVar != null) {
                            try {
                                wfd wfdVar = (wfd) hgdVar;
                                Parcel R = wfdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                wfdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", hgd.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ne1 ne1Var2 = (ne1) obaVar;
                        hze.e("Must be called from the main thread.");
                        nc9 nc9Var = ne1Var2.j;
                        if (nc9Var == null) {
                            g = 0;
                        } else {
                            g = nc9Var.g() - ne1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        jod.b(parcel);
                        ((ne1) obaVar).k = CastDevice.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        jod.b(parcel);
                        ((ne1) obaVar).k = CastDevice.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        jod.b(parcel);
                        ne1 ne1Var3 = (ne1) obaVar;
                        CastDevice b2 = CastDevice.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ne1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ne1Var3.k = b2;
                                hg6 hg6Var = ne1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                hg6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ne1Var3.k) != null) {
                                    jof jofVar = ne1Var3.h;
                                    if (jofVar != null) {
                                        hg6 hg6Var2 = jof.v;
                                        Log.i(hg6Var2.a, hg6Var2.d("update Cast device to %s", castDevice));
                                        jofVar.o = castDevice;
                                        jofVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((tpf) it.next()).getClass();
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
                gfd gfdVar = (gfd) obj;
                me1 me1Var = gfdVar.d;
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
                        String str3 = gfdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = me1Var.e;
                    parcel2.writeNoException();
                    int i4 = jod.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                jod.b(parcel);
                um5 f = new ne1(gfdVar.a, gfdVar.b, readString, gfdVar.d, gfdVar.e, new jof(gfdVar.a, me1Var, gfdVar.e)).f();
                parcel2.writeNoException();
                jod.d(parcel2, f);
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
                jod.b(parcel);
                z6e.a((z6e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                ne1 ne1Var4 = (ne1) obj;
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
                            jod.b(parcel);
                            ne1.g(ne1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        jod.b(parcel);
                        and andVar = ne1Var4.i;
                        if (andVar != null && andVar.G == 2) {
                            xmb b3 = ymb.b();
                            b3.a = new nmb(andVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            andVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    c46 c46Var = (c46) jod.a(parcel, c46.CREATOR);
                    jod.b(parcel);
                    and andVar2 = ne1Var4.i;
                    if (andVar2 != null && andVar2.G == 2) {
                        xmb b4 = ymb.b();
                        b4.a = new gq9(andVar2, readString3, c46Var, (byte) 22);
                        b4.d = (char) 8406;
                        andVar2.e(1, b4.a()).addOnCompleteListener(new obd(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                jod.b(parcel);
                and andVar3 = ne1Var4.i;
                if (andVar3 != null && andVar3.G == 2) {
                    xmb b5 = ymb.b();
                    b5.a = new hkd(andVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    andVar3.e(1, b5.a()).addOnCompleteListener(new u6e(this, (byte) 6));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public tdd(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    public tdd(oba obaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = obaVar;
    }

    public tdd(gfd gfdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = gfdVar;
    }

    public tdd(z6e z6eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = z6eVar;
    }
}
