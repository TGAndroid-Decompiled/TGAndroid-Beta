package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
public abstract class s0f extends zcd implements IInterface {
    public final int b;

    public s0f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        boolean z;
        if (bArr.length == 25) {
            z = true;
        } else {
            z = false;
        }
        o5f.b(z);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            w47.b(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.b);
            return true;
        }
        uy7 uy7Var = new uy7(T());
        parcel2.writeNoException();
        iud.b(parcel2, uy7Var);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s0f) {
            try {
                s0f s0fVar = (s0f) obj;
                if (s0fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) uy7.U(new uy7(s0fVar.T())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }
}
