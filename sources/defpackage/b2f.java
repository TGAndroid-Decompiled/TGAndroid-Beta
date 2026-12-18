package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class b2f extends fi0 {
    public final nje q;

    public b2f(nje njeVar, esd esdVar) {
        super(om2.j, esdVar);
        this.q = njeVar;
    }

    @Override
    public final void n(oa5 oa5Var) {
        nje njeVar = this.q;
        adf adfVar = (adf) oa5Var;
        v7f v7fVar = new v7f(this);
        try {
            u2f u2fVar = njeVar.r;
            int c = u2fVar.c();
            byte[] bArr = new byte[c];
            nue.b(u2fVar, bArr, c);
            njeVar.b = bArr;
            kvf kvfVar = (kvf) adfVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = m6e.a;
            obtain.writeStrongBinder(v7fVar);
            obtain.writeInt(1);
            njeVar.writeToParcel(obtain, 0);
            try {
                kvfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
