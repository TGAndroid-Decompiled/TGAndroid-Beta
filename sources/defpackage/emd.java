package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledFuture;
public final class emd implements OnCompleteListener, azb, qp9 {
    public final byte a;
    public final Object b;

    public emd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        qqd qqdVar = (qqd) obj;
        qqdVar.getClass();
        drd drdVar = new drd((TaskCompletionSource) obj2);
        jp jpVar = new jp(new st2(-1, -1, 0, true), false);
        jpVar.c = false;
        xqd xqdVar = (xqd) ((brd) qqdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = ypd.a;
        obtain.writeStrongBinder(drdVar);
        obtain.writeInt(1);
        ((uqd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        jpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xqdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final Object i() {
        zjd zjdVar = (zjd) this.b;
        for (nc0 nc0Var : (Iterable) ((p8a) zjdVar.c).c(new xt9((byte) 23))) {
            ((re3) zjdVar.d).C(nc0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((sod) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }
}
