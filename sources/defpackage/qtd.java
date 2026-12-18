package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class qtd implements bm8, t2e, z4g, qp9 {
    public static final rxe a(Object obj, Object obj2) {
        rxe rxeVar = (rxe) obj;
        rxe rxeVar2 = (rxe) obj2;
        if (!rxeVar2.isEmpty()) {
            if (!rxeVar.a) {
                if (rxeVar.isEmpty()) {
                    rxeVar = new rxe();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(rxeVar);
                    linkedHashMap.a = true;
                    rxeVar = linkedHashMap;
                }
            }
            rxeVar.c();
            if (!rxeVar2.isEmpty()) {
                rxeVar.putAll(rxeVar2);
            }
        }
        return rxeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        n2f n2fVar = (n2f) ((a7g) obj).k();
        woe woeVar = new woe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = l7e.a;
        obtain.writeStrongBinder(woeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            n2fVar.a.transact(1, obtain, obtain2, 0);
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

    @Override
    public final Object d(eu9 eu9Var) {
        return null;
    }
}
