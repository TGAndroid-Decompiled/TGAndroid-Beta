package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class old implements xld, eof, hd9 {
    public static final xge a(Object obj, Object obj2) {
        xge xgeVar = (xge) obj;
        xge xgeVar2 = (xge) obj2;
        if (!xgeVar2.isEmpty()) {
            if (!xgeVar.a) {
                if (xgeVar.isEmpty()) {
                    xgeVar = new xge();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(xgeVar);
                    linkedHashMap.a = true;
                    xgeVar = linkedHashMap;
                }
            }
            xgeVar.c();
            if (!xgeVar2.isEmpty()) {
                xgeVar.putAll(xgeVar2);
            }
        }
        return xgeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sle sleVar = (sle) ((fqf) obj).k();
        c8e c8eVar = new c8e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = pqd.a;
        obtain.writeStrongBinder(c8eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            sleVar.a.transact(1, obtain, obtain2, 0);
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
