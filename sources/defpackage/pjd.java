package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class pjd extends zcd {
    public final byte b = 2;
    public final Object c;

    public pjd(t32 t32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = t32Var;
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
                t32 t32Var = (t32) obj;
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
                    fud.b(parcel);
                    t32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                uy7 uy7Var = new uy7(t32Var);
                parcel2.writeNoException();
                fud.d(parcel2, uy7Var);
                return true;
            case 1:
                vga vgaVar = (vga) obj;
                switch (i) {
                    case 1:
                        uy7 uy7Var2 = new uy7(vgaVar);
                        parcel2.writeNoException();
                        fud.d(parcel2, uy7Var2);
                        return true;
                    case 2:
                        fud.b(parcel);
                        ((xe1) vgaVar).i((Bundle) fud.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        fud.b(parcel);
                        ((xe1) vgaVar).i((Bundle) fud.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = fud.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        fud.b(parcel);
                        xe1 xe1Var = (xe1) vgaVar;
                        dmd dmdVar = xe1Var.e;
                        if (dmdVar != null) {
                            try {
                                sld sldVar = (sld) dmdVar;
                                Parcel R = sldVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                sldVar.V(R, 6);
                            } catch (RemoteException e) {
                                xe1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", dmd.class.getSimpleName());
                            }
                            xe1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        xe1 xe1Var2 = (xe1) vgaVar;
                        o5f.e("Must be called from the main thread.");
                        yh9 yh9Var = xe1Var2.j;
                        if (yh9Var == null) {
                            g = 0;
                        } else {
                            g = yh9Var.g() - xe1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        fud.b(parcel);
                        ((xe1) vgaVar).k = CastDevice.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        fud.b(parcel);
                        ((xe1) vgaVar).k = CastDevice.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        fud.b(parcel);
                        xe1 xe1Var3 = (xe1) vgaVar;
                        CastDevice b2 = CastDevice.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(xe1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = xe1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                xe1Var3.k = b2;
                                ek6 ek6Var = xe1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ek6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = xe1Var3.k) != null) {
                                    fuf fufVar = xe1Var3.h;
                                    if (fufVar != null) {
                                        ek6 ek6Var2 = fuf.v;
                                        Log.i(ek6Var2.a, ek6Var2.d("update Cast device to %s", castDevice));
                                        fufVar.o = castDevice;
                                        fufVar.b();
                                    }
                                    Iterator it = new HashSet(xe1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((qvf) it.next()).getClass();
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
                cld cldVar = (cld) obj;
                we1 we1Var = cldVar.d;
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
                        String str3 = cldVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = we1Var.e;
                    parcel2.writeNoException();
                    int i4 = fud.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                fud.b(parcel);
                nq5 f = new xe1(cldVar.a, cldVar.b, readString, cldVar.d, cldVar.e, new fuf(cldVar.a, we1Var, cldVar.e)).f();
                parcel2.writeNoException();
                fud.d(parcel2, f);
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
                fud.b(parcel);
                uce.a((uce) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                xe1 xe1Var4 = (xe1) obj;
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
                            fud.b(parcel);
                            xe1.g(xe1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        fud.b(parcel);
                        xsd xsdVar = xe1Var4.i;
                        if (xsdVar != null && xsdVar.G == 2) {
                            isb b3 = jsb.b();
                            b3.a = new vec(xsdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            xsdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    y76 y76Var = (y76) fud.a(parcel, y76.CREATOR);
                    fud.b(parcel);
                    xsd xsdVar2 = xe1Var4.i;
                    if (xsdVar2 != null && xsdVar2.G == 2) {
                        isb b4 = jsb.b();
                        b4.a = new kv9(xsdVar2, readString3, y76Var, (byte) 22);
                        b4.d = (char) 8406;
                        xsdVar2.e(1, b4.a()).addOnCompleteListener(new cke(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                fud.b(parcel);
                xsd xsdVar3 = xe1Var4.i;
                if (xsdVar3 != null && xsdVar3.G == 2) {
                    isb b5 = jsb.b();
                    b5.a = new eqd(xsdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    xsdVar3.e(1, b5.a()).addOnCompleteListener(new awd(this, (byte) 8));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public pjd(xe1 xe1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = xe1Var;
    }

    public pjd(vga vgaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = vgaVar;
    }

    public pjd(cld cldVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = cldVar;
    }

    public pjd(uce uceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = uceVar;
    }
}
