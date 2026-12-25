package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class uud implements nm8, z3e, c6g, iq9 {
    public static final wye a(Object obj, Object obj2) {
        wye wyeVar = (wye) obj;
        wye wyeVar2 = (wye) obj2;
        if (!wyeVar2.isEmpty()) {
            if (!wyeVar.a) {
                if (wyeVar.isEmpty()) {
                    wyeVar = new wye();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(wyeVar);
                    linkedHashMap.a = true;
                    wyeVar = linkedHashMap;
                }
            }
            wyeVar.c();
            if (!wyeVar2.isEmpty()) {
                wyeVar.putAll(wyeVar2);
            }
        }
        return wyeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        r3f r3fVar = (r3f) ((d8g) obj).k();
        cqe cqeVar = new cqe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = r8e.a;
        obtain.writeStrongBinder(cqeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            r3fVar.a.transact(1, obtain, obtain2, 0);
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
    public final Object d(vu9 vu9Var) {
        return null;
    }
}
