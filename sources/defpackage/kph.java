package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class kph extends di0 {
    public final y6h q;

    public kph(y6h y6hVar, rfg rfgVar) {
        super(ij2.j, rfgVar);
        this.q = y6hVar;
    }

    @Override
    public final void n(w45 w45Var) {
        y6h y6hVar = this.q;
        i0i i0iVar = (i0i) w45Var;
        dvh dvhVar = new dvh(this);
        try {
            cqh cqhVar = y6hVar.r;
            int c = cqhVar.c();
            byte[] bArr = new byte[c];
            xhh.b(cqhVar, bArr, c);
            y6hVar.b = bArr;
            rii riiVar = (rii) i0iVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = ztg.a;
            obtain.writeStrongBinder(dvhVar);
            obtain.writeInt(1);
            y6hVar.writeToParcel(obtain, 0);
            try {
                riiVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
