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

    public bhd(l32 l32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = l32Var;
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
                l32 l32Var = (l32) obj;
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
                    l32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                zv7 zv7Var = new zv7(l32Var);
                parcel2.writeNoException();
                srd.d(parcel2, zv7Var);
                return true;
            case 1:
                iea ieaVar = (iea) obj;
                switch (i) {
                    case 1:
                        zv7 zv7Var2 = new zv7(ieaVar);
                        parcel2.writeNoException();
                        srd.d(parcel2, zv7Var2);
                        return true;
                    case 2:
                        srd.b(parcel);
                        ((ne1) ieaVar).i((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        srd.b(parcel);
                        ((ne1) ieaVar).i((Bundle) srd.a(parcel, Bundle.CREATOR));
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
                        ne1 ne1Var = (ne1) ieaVar;
                        pjd pjdVar = ne1Var.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                ejdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pjd.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ne1 ne1Var2 = (ne1) ieaVar;
                        u2f.e("Must be called from the main thread.");
                        ff9 ff9Var = ne1Var2.j;
                        if (ff9Var == null) {
                            g = 0;
                        } else {
                            g = ff9Var.g() - ne1Var2.j.a();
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
                        ((ne1) ieaVar).k = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        srd.b(parcel);
                        ((ne1) ieaVar).k = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        srd.b(parcel);
                        ne1 ne1Var3 = (ne1) ieaVar;
                        CastDevice b2 = CastDevice.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ne1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ne1Var3.k = b2;
                                ki6 ki6Var = ne1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ki6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ne1Var3.k) != null) {
                                    rrf rrfVar = ne1Var3.h;
                                    if (rrfVar != null) {
                                        ki6 ki6Var2 = rrf.v;
                                        Log.i(ki6Var2.a, ki6Var2.d("update Cast device to %s", castDevice));
                                        rrfVar.o = castDevice;
                                        rrfVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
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
                me1 me1Var = oidVar.d;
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
                    boolean z = me1Var.e;
                    parcel2.writeNoException();
                    int i4 = srd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                srd.b(parcel);
                wo5 f = new ne1(oidVar.a, oidVar.b, readString, oidVar.d, oidVar.e, new rrf(oidVar.a, me1Var, oidVar.e)).f();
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
                            srd.b(parcel);
                            ne1.g(ne1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        srd.b(parcel);
                        kqd kqdVar = ne1Var4.i;
                        if (kqdVar != null && kqdVar.G == 2) {
                            tpb b3 = upb.b();
                            b3.a = new qib(kqdVar, readString2, false, (byte) 16);
                            b3.d = (char) 8409;
                            kqdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    d66 d66Var = (d66) srd.a(parcel, d66.CREATOR);
                    srd.b(parcel);
                    kqd kqdVar2 = ne1Var4.i;
                    if (kqdVar2 != null && kqdVar2.G == 2) {
                        tpb b4 = upb.b();
                        b4.a = new ys9(kqdVar2, readString3, d66Var, (byte) 22);
                        b4.d = (char) 8406;
                        kqdVar2.e(1, b4.a()).addOnCompleteListener(new wed(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                srd.b(parcel);
                kqd kqdVar3 = ne1Var4.i;
                if (kqdVar3 != null && kqdVar3.G == 2) {
                    tpb b5 = upb.b();
                    b5.a = new qnd(kqdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    kqdVar3.e(1, b5.a()).addOnCompleteListener(new mhe(this, (byte) 5));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public bhd(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    public bhd(iea ieaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ieaVar;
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
