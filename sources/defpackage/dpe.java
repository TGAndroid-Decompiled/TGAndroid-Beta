package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class dpe extends mh0 {
    public final p6e q;

    public dpe(p6e p6eVar, afd afdVar) {
        super(vk2.j, afdVar);
        this.q = p6eVar;
    }

    @Override
    public final void n(c45 c45Var) {
        p6e p6eVar = this.q;
        b0f b0fVar = (b0f) c45Var;
        wue wueVar = new wue(this);
        try {
            vpe vpeVar = p6eVar.r;
            int c = vpeVar.c();
            byte[] bArr = new byte[c];
            ohe.b(vpeVar, bArr, c);
            p6eVar.b = bArr;
            mif mifVar = (mif) b0fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = otd.a;
            obtain.writeStrongBinder(wueVar);
            obtain.writeInt(1);
            p6eVar.writeToParcel(obtain, 0);
            try {
                mifVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
