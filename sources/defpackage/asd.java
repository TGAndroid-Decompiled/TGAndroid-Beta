package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class asd implements jsd, puf, ri9 {
    public static final hne a(Object obj, Object obj2) {
        hne hneVar = (hne) obj;
        hne hneVar2 = (hne) obj2;
        if (!hneVar2.isEmpty()) {
            if (!hneVar.a) {
                if (hneVar.isEmpty()) {
                    hneVar = new hne();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(hneVar);
                    linkedHashMap.a = true;
                    hneVar = linkedHashMap;
                }
            }
            hneVar.c();
            if (!hneVar2.isEmpty()) {
                hneVar.putAll(hneVar2);
            }
        }
        return hneVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cse cseVar = (cse) ((qwf) obj).k();
        mee meeVar = new mee((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = axd.a;
        obtain.writeStrongBinder(meeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            cseVar.a.transact(1, obtain, obtain2, 0);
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
