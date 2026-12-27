package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class alh extends lnd implements dj0 {
    public TaskCompletionSource d;
    public final dtf[] e;

    public alh(dtf[] dtfVarArr) {
        super(null, false, 9004);
        this.e = dtfVarArr;
    }

    @Override
    public final void a(qv9 qv9Var) {
        n60 n60Var;
        Status status = (Status) qv9Var;
        boolean b = status.b();
        TaskCompletionSource taskCompletionSource = this.d;
        if (b) {
            taskCompletionSource.setResult(null);
            return;
        }
        String str = status.b;
        str = (str == null || str.isEmpty()) ? "User Action indexing error, please try again." : "User Action indexing error, please try again.";
        switch (status.a) {
            case 17510:
                n60Var = new n60(str);
                break;
            case 17511:
                n60Var = new n60(str);
                break;
            case 17512:
            default:
                n60Var = new n60(str);
                break;
            case 17513:
                n60Var = new n60(str);
                break;
            case 17514:
                n60Var = new n60(str);
                break;
        }
        taskCompletionSource.setException(n60Var);
    }

    @Override
    public final void c(sb5 sb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mhf mhfVar = (mhf) ((kif) sb5Var).k();
        ia3 ia3Var = new ia3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = nsf.a;
        obtain.writeStrongBinder(ia3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            mhfVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
