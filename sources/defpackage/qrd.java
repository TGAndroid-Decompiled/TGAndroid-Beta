package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class qrd implements zrd, fuf, oi9 {
    public static final xme a(Object obj, Object obj2) {
        xme xmeVar = (xme) obj;
        xme xmeVar2 = (xme) obj2;
        if (!xmeVar2.isEmpty()) {
            if (!xmeVar.a) {
                if (xmeVar.isEmpty()) {
                    xmeVar = new xme();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(xmeVar);
                    linkedHashMap.a = true;
                    xmeVar = linkedHashMap;
                }
            }
            xmeVar.c();
            if (!xmeVar2.isEmpty()) {
                xmeVar.putAll(xmeVar2);
            }
        }
        return xmeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sre sreVar = (sre) ((gwf) obj).k();
        cee ceeVar = new cee((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = qwd.a;
        obtain.writeStrongBinder(ceeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            sreVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
