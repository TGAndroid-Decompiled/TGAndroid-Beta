package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class kme extends ug0 {
    public final w3e q;

    public kme(w3e w3eVar, hcd hcdVar) {
        super(dk2.j, hcdVar);
        this.q = w3eVar;
    }

    @Override
    public final void n(s25 s25Var) {
        w3e w3eVar = this.q;
        jxe jxeVar = (jxe) s25Var;
        dse dseVar = new dse(this);
        try {
            cne cneVar = w3eVar.r;
            int c = cneVar.c();
            byte[] bArr = new byte[c];
            vee.b(cneVar, bArr, c);
            w3eVar.b = bArr;
            sff sffVar = (sff) jxeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = uqd.a;
            obtain.writeStrongBinder(dseVar);
            obtain.writeInt(1);
            w3eVar.writeToParcel(obtain, 0);
            try {
                sffVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
