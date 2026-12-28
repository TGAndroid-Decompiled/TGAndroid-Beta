package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class ceh extends ji0 {
    public final qvg q;

    public ceh(qvg qvgVar, h4g h4gVar) {
        super(tk2.j, h4gVar);
        this.q = qvgVar;
    }

    @Override
    public final void n(p75 p75Var) {
        qvg qvgVar = this.q;
        aph aphVar = (aph) p75Var;
        vjh vjhVar = new vjh(this);
        try {
            ueh uehVar = qvgVar.r;
            int c = uehVar.c();
            byte[] bArr = new byte[c];
            p6h.b(uehVar, bArr, c);
            qvgVar.b = bArr;
            l7i l7iVar = (l7i) aphVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = qig.a;
            obtain.writeStrongBinder(vjhVar);
            obtain.writeInt(1);
            qvgVar.writeToParcel(obtain, 0);
            try {
                l7iVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
