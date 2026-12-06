package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class mpd implements vpd, bsf, rg9 {
    public static final tke a(Object obj, Object obj2) {
        tke tkeVar = (tke) obj;
        tke tkeVar2 = (tke) obj2;
        if (!tkeVar2.isEmpty()) {
            if (!tkeVar.a) {
                if (tkeVar.isEmpty()) {
                    tkeVar = new tke();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(tkeVar);
                    linkedHashMap.a = true;
                    tkeVar = linkedHashMap;
                }
            }
            tkeVar.c();
            if (!tkeVar2.isEmpty()) {
                tkeVar.putAll(tkeVar2);
            }
        }
        return tkeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ope opeVar = (ope) ((cuf) obj).k();
        ybe ybeVar = new ybe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = nud.a;
        obtain.writeStrongBinder(ybeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            opeVar.a.transact(1, obtain, obtain2, 0);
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
