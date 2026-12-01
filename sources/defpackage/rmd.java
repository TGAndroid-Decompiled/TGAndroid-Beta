package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class rmd implements bnd, gpf, le9 {
    public static final zhe a(Object obj, Object obj2) {
        zhe zheVar = (zhe) obj;
        zhe zheVar2 = (zhe) obj2;
        if (!zheVar2.isEmpty()) {
            if (!zheVar.a) {
                if (zheVar.isEmpty()) {
                    zheVar = new zhe();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(zheVar);
                    linkedHashMap.a = true;
                    zheVar = linkedHashMap;
                }
            }
            zheVar.c();
            if (!zheVar2.isEmpty()) {
                zheVar.putAll(zheVar2);
            }
        }
        return zheVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ume umeVar = (ume) ((hrf) obj).k();
        e9e e9eVar = new e9e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = srd.a;
        obtain.writeStrongBinder(e9eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            umeVar.a.transact(1, obtain, obtain2, 0);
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
