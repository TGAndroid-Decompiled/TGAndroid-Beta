package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class omd implements ymd, dpf, ie9 {
    public static final whe a(Object obj, Object obj2) {
        whe wheVar = (whe) obj;
        whe wheVar2 = (whe) obj2;
        if (!wheVar2.isEmpty()) {
            if (!wheVar.a) {
                if (wheVar.isEmpty()) {
                    wheVar = new whe();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(wheVar);
                    linkedHashMap.a = true;
                    wheVar = linkedHashMap;
                }
            }
            wheVar.c();
            if (!wheVar2.isEmpty()) {
                wheVar.putAll(wheVar2);
            }
        }
        return wheVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        rme rmeVar = (rme) ((erf) obj).k();
        b9e b9eVar = new b9e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = prd.a;
        obtain.writeStrongBinder(b9eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            rmeVar.a.transact(1, obtain, obtain2, 0);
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
