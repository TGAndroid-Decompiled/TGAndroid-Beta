package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class dgd extends n9d {
    public final byte b = 4;
    public final Object c;

    public dgd(x22 x22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = x22Var;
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
                x22 x22Var = (x22) obj;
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
                    tqd.b(parcel);
                    x22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                jv7 jv7Var = new jv7(x22Var);
                parcel2.writeNoException();
                tqd.d(parcel2, jv7Var);
                return true;
            case 1:
                tda tdaVar = (tda) obj;
                switch (i) {
                    case 1:
                        jv7 jv7Var2 = new jv7(tdaVar);
                        parcel2.writeNoException();
                        tqd.d(parcel2, jv7Var2);
                        return true;
                    case 2:
                        tqd.b(parcel);
                        ((ae1) tdaVar).i((Bundle) tqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        tqd.b(parcel);
                        ((ae1) tdaVar).i((Bundle) tqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = tqd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        tqd.b(parcel);
                        ae1 ae1Var = (ae1) tdaVar;
                        rid ridVar = ae1Var.e;
                        if (ridVar != null) {
                            try {
                                gid gidVar = (gid) ridVar;
                                Parcel R = gidVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                gidVar.V(R, 6);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", rid.class.getSimpleName());
                            }
                            ae1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ae1 ae1Var2 = (ae1) tdaVar;
                        x1f.e("Must be called from the main thread.");
                        pe9 pe9Var = ae1Var2.j;
                        if (pe9Var == null) {
                            g = 0;
                        } else {
                            g = pe9Var.g() - ae1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        tqd.b(parcel);
                        ((ae1) tdaVar).k = CastDevice.b((Bundle) tqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        tqd.b(parcel);
                        ((ae1) tdaVar).k = CastDevice.b((Bundle) tqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        tqd.b(parcel);
                        ae1 ae1Var3 = (ae1) tdaVar;
                        CastDevice b2 = CastDevice.b((Bundle) tqd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ae1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ae1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ae1Var3.k = b2;
                                oh6 oh6Var = ae1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                oh6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ae1Var3.k) != null) {
                                    sqf sqfVar = ae1Var3.h;
                                    if (sqfVar != null) {
                                        oh6 oh6Var2 = sqf.v;
                                        Log.i(oh6Var2.a, oh6Var2.d("update Cast device to %s", castDevice));
                                        sqfVar.o = castDevice;
                                        sqfVar.b();
                                    }
                                    Iterator it = new HashSet(ae1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((csf) it.next()).getClass();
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
                qhd qhdVar = (qhd) obj;
                zd1 zd1Var = qhdVar.d;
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
                        String str3 = qhdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = zd1Var.e;
                    parcel2.writeNoException();
                    int i4 = tqd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                tqd.b(parcel);
                ao5 f = new ae1(qhdVar.a, qhdVar.b, readString, qhdVar.d, qhdVar.e, new sqf(qhdVar.a, zd1Var, qhdVar.e)).f();
                parcel2.writeNoException();
                tqd.d(parcel2, f);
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
                tqd.b(parcel);
                i9e.a((i9e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                ae1 ae1Var4 = (ae1) obj;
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
                            tqd.b(parcel);
                            ae1.g(ae1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        tqd.b(parcel);
                        lpd lpdVar = ae1Var4.i;
                        if (lpdVar != null && lpdVar.G == 2) {
                            apb b3 = bpb.b();
                            b3.a = new qob(lpdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            lpdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    h56 h56Var = (h56) tqd.a(parcel, h56.CREATOR);
                    tqd.b(parcel);
                    lpd lpdVar2 = ae1Var4.i;
                    if (lpdVar2 != null && lpdVar2.G == 2) {
                        apb b4 = bpb.b();
                        b4.a = new is9(lpdVar2, readString3, h56Var, (byte) 22);
                        b4.d = (char) 8406;
                        lpdVar2.e(1, b4.a()).addOnCompleteListener(new v3e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                tqd.b(parcel);
                lpd lpdVar3 = ae1Var4.i;
                if (lpdVar3 != null && lpdVar3.G == 2) {
                    apb b5 = bpb.b();
                    b5.a = new rmd(lpdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    lpdVar3.e(1, b5.a()).addOnCompleteListener(new osd(this, (byte) 8));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public dgd(ae1 ae1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ae1Var;
    }

    public dgd(tda tdaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = tdaVar;
    }

    public dgd(qhd qhdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = qhdVar;
    }

    public dgd(i9e i9eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = i9eVar;
    }
}
