package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class smd implements cnd, hpf, me9 {
    public static final aie a(Object obj, Object obj2) {
        aie aieVar = (aie) obj;
        aie aieVar2 = (aie) obj2;
        if (!aieVar2.isEmpty()) {
            if (!aieVar.a) {
                if (aieVar.isEmpty()) {
                    aieVar = new aie();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(aieVar);
                    linkedHashMap.a = true;
                    aieVar = linkedHashMap;
                }
            }
            aieVar.c();
            if (!aieVar2.isEmpty()) {
                aieVar.putAll(aieVar2);
            }
        }
        return aieVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        vme vmeVar = (vme) ((irf) obj).k();
        f9e f9eVar = new f9e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = trd.a;
        obtain.writeStrongBinder(f9eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            vmeVar.a.transact(1, obtain, obtain2, 0);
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
