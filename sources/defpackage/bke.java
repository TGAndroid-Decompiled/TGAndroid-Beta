package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class bke extends kh0 {
    public final m1e q;

    public bke(m1e m1eVar, x9d x9dVar) {
        super(ik2.j, x9dVar);
        this.q = m1eVar;
    }

    @Override
    public final void n(w15 w15Var) {
        m1e m1eVar = this.q;
        zue zueVar = (zue) w15Var;
        upe upeVar = new upe(this);
        try {
            tke tkeVar = m1eVar.r;
            int c = tkeVar.c();
            byte[] bArr = new byte[c];
            mce.b(tkeVar, bArr, c);
            m1eVar.b = bArr;
            jdf jdfVar = (jdf) zueVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = kod.a;
            obtain.writeStrongBinder(upeVar);
            obtain.writeInt(1);
            m1eVar.writeToParcel(obtain, 0);
            try {
                jdfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
