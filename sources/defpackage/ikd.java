package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class ikd implements rkd, ymf, kc9 {
    public static final rfe a(Object obj, Object obj2) {
        rfe rfeVar = (rfe) obj;
        rfe rfeVar2 = (rfe) obj2;
        if (!rfeVar2.isEmpty()) {
            if (!rfeVar.a) {
                if (rfeVar.isEmpty()) {
                    rfeVar = new rfe();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(rfeVar);
                    linkedHashMap.a = true;
                    rfeVar = linkedHashMap;
                }
            }
            rfeVar.c();
            if (!rfeVar2.isEmpty()) {
                rfeVar.putAll(rfeVar2);
            }
        }
        return rfeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        mke mkeVar = (mke) ((zof) obj).k();
        w6e w6eVar = new w6e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = jpd.a;
        obtain.writeStrongBinder(w6eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            mkeVar.a.transact(1, obtain, obtain2, 0);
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
