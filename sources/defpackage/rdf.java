package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class rdf implements z48, xg8, pig, tki, pj9 {
    public static final ndh a(Object obj, Object obj2) {
        ndh ndhVar = (ndh) obj;
        ndh ndhVar2 = (ndh) obj2;
        if (!ndhVar2.isEmpty()) {
            if (!ndhVar.a) {
                if (ndhVar.isEmpty()) {
                    ndhVar = new ndh();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(ndhVar);
                    linkedHashMap.a = true;
                    ndhVar = linkedHashMap;
                }
            }
            ndhVar.c();
            if (!ndhVar2.isEmpty()) {
                ndhVar.putAll(ndhVar2);
            }
        }
        return ndhVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hih hihVar = (hih) ((umi) obj).k();
        t4h t4hVar = new t4h((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = jng.a;
        obtain.writeStrongBinder(t4hVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            hihVar.a.transact(1, obtain, obtain2, 0);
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
    public final Object f(do9 do9Var) {
        return null;
    }
}
