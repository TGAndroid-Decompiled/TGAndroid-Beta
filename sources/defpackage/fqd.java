package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class fqd implements oqd, usf, vh9 {
    public static final mle a(Object obj, Object obj2) {
        mle mleVar = (mle) obj;
        mle mleVar2 = (mle) obj2;
        if (!mleVar2.isEmpty()) {
            if (!mleVar.a) {
                if (mleVar.isEmpty()) {
                    mleVar = new mle();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(mleVar);
                    linkedHashMap.a = true;
                    mleVar = linkedHashMap;
                }
            }
            mleVar.c();
            if (!mleVar2.isEmpty()) {
                mleVar.putAll(mleVar2);
            }
        }
        return mleVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hqe hqeVar = (hqe) ((vuf) obj).k();
        rce rceVar = new rce((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = fvd.a;
        obtain.writeStrongBinder(rceVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            hqeVar.a.transact(1, obtain, obtain2, 0);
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
