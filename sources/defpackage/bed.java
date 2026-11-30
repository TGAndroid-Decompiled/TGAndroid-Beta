package defpackage;

import android.os.Bundle;
import android.os.Parcel;
public abstract class bed extends r6d {
    public final byte b;

    public bed(byte b) {
        super("com.google.android.gms.cast.internal.IBundleCallback", (byte) 4);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", (byte) 4);
                return;
            default:
                return;
        }
    }

    public abstract void T(wr wrVar, String str, String str2, boolean z);

    public abstract void U(Bundle bundle);

    public abstract void V(int i);

    public abstract void W(int i);

    public abstract void X(int i);

    public abstract void Y(qcd qcdVar);

    public abstract void Z(int i);

    public void a0(String str, byte[] bArr) {
        omd.H.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    public abstract void c0(cdd cddVar);

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                xnd.b(parcel);
                U((Bundle) xnd.a(parcel, Bundle.CREATOR));
                return true;
            default:
                switch (i) {
                    case 1:
                        int readInt = parcel.readInt();
                        xnd.b(parcel);
                        d0(readInt);
                        break;
                    case 2:
                        wr wrVar = (wr) xnd.a(parcel, wr.CREATOR);
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        xnd.b(parcel);
                        T(wrVar, readString, readString2, z);
                        break;
                    case 3:
                        int readInt2 = parcel.readInt();
                        xnd.b(parcel);
                        V(readInt2);
                        break;
                    case 4:
                        parcel.readString();
                        parcel.readDouble();
                        int i2 = xnd.a;
                        parcel.readInt();
                        xnd.b(parcel);
                        g0();
                        break;
                    case 5:
                        String readString3 = parcel.readString();
                        String readString4 = parcel.readString();
                        xnd.b(parcel);
                        i0(readString3, readString4);
                        break;
                    case 6:
                        String readString5 = parcel.readString();
                        byte[] createByteArray = parcel.createByteArray();
                        xnd.b(parcel);
                        a0(readString5, createByteArray);
                        break;
                    case 7:
                        int readInt3 = parcel.readInt();
                        xnd.b(parcel);
                        X(readInt3);
                        break;
                    case 8:
                        int readInt4 = parcel.readInt();
                        xnd.b(parcel);
                        Z(readInt4);
                        break;
                    case 9:
                        int readInt5 = parcel.readInt();
                        xnd.b(parcel);
                        W(readInt5);
                        break;
                    case 10:
                        parcel.readString();
                        long readLong = parcel.readLong();
                        int readInt6 = parcel.readInt();
                        xnd.b(parcel);
                        f0(readInt6, readLong);
                        break;
                    case 11:
                        parcel.readString();
                        long readLong2 = parcel.readLong();
                        xnd.b(parcel);
                        e0(readLong2);
                        break;
                    case 12:
                        xnd.b(parcel);
                        Y((qcd) xnd.a(parcel, qcd.CREATOR));
                        break;
                    case 13:
                        xnd.b(parcel);
                        c0((cdd) xnd.a(parcel, cdd.CREATOR));
                        break;
                    case 14:
                        int readInt7 = parcel.readInt();
                        xnd.b(parcel);
                        b0(readInt7);
                        break;
                    case 15:
                        int readInt8 = parcel.readInt();
                        xnd.b(parcel);
                        h0(readInt8);
                        break;
                    default:
                        return false;
                }
                return true;
        }
    }

    public abstract void d0(int i);

    public abstract void e0(long j);

    public abstract void f0(int i, long j);

    public void g0() {
        omd.H.b("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    public abstract void i0(String str, String str2);

    public void b0(int i) {
    }

    public void h0(int i) {
    }
}
