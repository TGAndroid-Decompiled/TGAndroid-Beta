package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class jne extends hh0 {
    public final v4e q;

    public jne(v4e v4eVar, gdd gddVar) {
        super(qk2.j, gddVar);
        this.q = v4eVar;
    }

    @Override
    public final void n(n35 n35Var) {
        v4e v4eVar = this.q;
        hye hyeVar = (hye) n35Var;
        cte cteVar = new cte(this);
        try {
            boe boeVar = v4eVar.r;
            int c = boeVar.c();
            byte[] bArr = new byte[c];
            ufe.b(boeVar, bArr, c);
            v4eVar.b = bArr;
            sgf sgfVar = (sgf) hyeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = urd.a;
            obtain.writeStrongBinder(cteVar);
            obtain.writeInt(1);
            v4eVar.writeToParcel(obtain, 0);
            try {
                sgfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
