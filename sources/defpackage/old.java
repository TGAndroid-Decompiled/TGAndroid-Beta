package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class old extends xed {
    public final byte b = 4;
    public final Object c;

    public old(p32 p32Var) {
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
                    ewd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                kz7 kz7Var = new kz7(p32Var);
                parcel2.writeNoException();
                ewd.d(parcel2, kz7Var);
                return true;
            case 1:
                dia diaVar = (dia) obj;
                switch (i) {
                    case 1:
                        kz7 kz7Var2 = new kz7(diaVar);
                        parcel2.writeNoException();
                        ewd.d(parcel2, kz7Var2);
                        return true;
                    case 2:
                        ewd.b(parcel);
                        ((af1) diaVar).i((Bundle) ewd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        ewd.b(parcel);
                        ((af1) diaVar).i((Bundle) ewd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = ewd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ewd.b(parcel);
                        af1 af1Var = (af1) diaVar;
                        cod codVar = af1Var.e;
                        if (codVar != null) {
                            try {
                                rnd rndVar = (rnd) codVar;
                                Parcel R = rndVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                rndVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", cod.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        af1 af1Var2 = (af1) diaVar;
                        n7f.e("Must be called from the main thread.");
                        xi9 xi9Var = af1Var2.j;
                        if (xi9Var == null) {
                            g = 0;
                        } else {
                            g = xi9Var.g() - af1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        ewd.b(parcel);
                        ((af1) diaVar).k = CastDevice.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        ewd.b(parcel);
                        ((af1) diaVar).k = CastDevice.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        ewd.b(parcel);
                        af1 af1Var3 = (af1) diaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                af1Var3.k = b2;
                                el6 el6Var = af1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                el6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = af1Var3.k) != null) {
                                    ewf ewfVar = af1Var3.h;
                                    if (ewfVar != null) {
                                        el6 el6Var2 = ewf.v;
                                        Log.i(el6Var2.a, el6Var2.d("update Cast device to %s", castDevice));
                                        ewfVar.o = castDevice;
                                        ewfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((oxf) it.next()).getClass();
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
                bnd bndVar = (bnd) obj;
                ze1 ze1Var = bndVar.d;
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
                        String str3 = bndVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = ewd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                ewd.b(parcel);
                mr5 f = new af1(bndVar.a, bndVar.b, readString, bndVar.d, bndVar.e, new ewf(bndVar.a, ze1Var, bndVar.e)).f();
                parcel2.writeNoException();
                ewd.d(parcel2, f);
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
                ewd.b(parcel);
                tee.a((tee) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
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
                            ewd.b(parcel);
                            af1.g(af1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        ewd.b(parcel);
                        wud wudVar = af1Var4.i;
                        if (wudVar != null && wudVar.G == 2) {
                            dub b3 = eub.b();
                            b3.a = new ugc(wudVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            wudVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    x86 x86Var = (x86) ewd.a(parcel, x86.CREATOR);
                    ewd.b(parcel);
                    wud wudVar2 = af1Var4.i;
                    if (wudVar2 != null && wudVar2.G == 2) {
                        dub b4 = eub.b();
                        b4.a = new en9((Object) wudVar2, readString3, (Object) x86Var, (byte) 24);
                        b4.d = (char) 8406;
                        wudVar2.e(1, b4.a()).addOnCompleteListener(new q1e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ewd.b(parcel);
                wud wudVar3 = af1Var4.i;
                if (wudVar3 != null && wudVar3.G == 2) {
                    dub b5 = eub.b();
                    b5.a = new dsd(wudVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    wudVar3.e(1, b5.a()).addOnCompleteListener(new ejd(this, (byte) 12));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public old(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    public old(dia diaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = diaVar;
    }

    public old(bnd bndVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = bndVar;
    }

    public old(tee teeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = teeVar;
    }
}
