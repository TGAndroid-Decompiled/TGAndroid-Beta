package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class vng extends cj0 {
    public final j5g q;

    public vng(j5g j5gVar, xdf xdfVar) {
        super(jn2.j, xdfVar);
        this.q = j5gVar;
    }

    @Override
    public final void n(sb5 sb5Var) {
        j5g j5gVar = this.q;
        tyg tygVar = (tyg) sb5Var;
        otg otgVar = new otg(this);
        try {
            nog nogVar = j5gVar.r;
            int c = nogVar.c();
            byte[] bArr = new byte[c];
            hgg.b(nogVar, bArr, c);
            j5gVar.b = bArr;
            dhh dhhVar = (dhh) tygVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = isf.a;
            obtain.writeStrongBinder(otgVar);
            obtain.writeInt(1);
            j5gVar.writeToParcel(obtain, 0);
            try {
                dhhVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
