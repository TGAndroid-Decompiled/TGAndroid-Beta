package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class rnd implements bod, gqf, bf9 {
    public static final yie a(Object obj, Object obj2) {
        yie yieVar = (yie) obj;
        yie yieVar2 = (yie) obj2;
        if (!yieVar2.isEmpty()) {
            if (!yieVar.a) {
                if (yieVar.isEmpty()) {
                    yieVar = new yie();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(yieVar);
                    linkedHashMap.a = true;
                    yieVar = linkedHashMap;
                }
            }
            yieVar.c();
            if (!yieVar2.isEmpty()) {
                yieVar.putAll(yieVar2);
            }
        }
        return yieVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        tne tneVar = (tne) ((hsf) obj).k();
        dae daeVar = new dae((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = ssd.a;
        obtain.writeStrongBinder(daeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            tneVar.a.transact(1, obtain, obtain2, 0);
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
