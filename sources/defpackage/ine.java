package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class ine extends hh0 {
    public final u4e q;

    public ine(u4e u4eVar, fdd fddVar) {
        super(qk2.j, fddVar);
        this.q = u4eVar;
    }

    @Override
    public final void n(m35 m35Var) {
        u4e u4eVar = this.q;
        gye gyeVar = (gye) m35Var;
        bte bteVar = new bte(this);
        try {
            aoe aoeVar = u4eVar.r;
            int c = aoeVar.c();
            byte[] bArr = new byte[c];
            tfe.b(aoeVar, bArr, c);
            u4eVar.b = bArr;
            rgf rgfVar = (rgf) gyeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = trd.a;
            obtain.writeStrongBinder(bteVar);
            obtain.writeInt(1);
            u4eVar.writeToParcel(obtain, 0);
            try {
                rgfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
