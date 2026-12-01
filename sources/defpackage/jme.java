package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class jme extends ug0 {
    public final v3e q;

    public jme(v3e v3eVar, gcd gcdVar) {
        super(dk2.j, gcdVar);
        this.q = v3eVar;
    }

    @Override
    public final void n(t25 t25Var) {
        v3e v3eVar = this.q;
        ixe ixeVar = (ixe) t25Var;
        cse cseVar = new cse(this);
        try {
            bne bneVar = v3eVar.r;
            int c = bneVar.c();
            byte[] bArr = new byte[c];
            uee.b(bneVar, bArr, c);
            v3eVar.b = bArr;
            rff rffVar = (rff) ixeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = tqd.a;
            obtain.writeStrongBinder(cseVar);
            obtain.writeInt(1);
            v3eVar.writeToParcel(obtain, 0);
            try {
                rffVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
