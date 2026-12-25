package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class g3f extends fj0 {
    public final uke q;

    public g3f(uke ukeVar, itd itdVar) {
        super(pn2.j, itdVar);
        this.q = ukeVar;
    }

    @Override
    public final void n(vb5 vb5Var) {
        uke ukeVar = this.q;
        eef eefVar = (eef) vb5Var;
        z8f z8fVar = new z8f(this);
        try {
            y3f y3fVar = ukeVar.r;
            int c = y3fVar.c();
            byte[] bArr = new byte[c];
            sve.b(y3fVar, bArr, c);
            ukeVar.b = bArr;
            owf owfVar = (owf) eefVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = s7e.a;
            obtain.writeStrongBinder(z8fVar);
            obtain.writeInt(1);
            ukeVar.writeToParcel(obtain, 0);
            try {
                owfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
