package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hzf extends f2c implements gi0 {
    public TaskCompletionSource d;
    public final h7e[] e;

    public hzf(h7e[] h7eVarArr) {
        super(null, false, 9004);
        this.e = h7eVarArr;
    }

    @Override
    public final void a(eu9 eu9Var) {
        p50 p50Var;
        Status status = (Status) eu9Var;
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
                p50Var = new p50(str);
                break;
            case 17511:
                p50Var = new p50(str);
                break;
            case 17512:
            default:
                p50Var = new p50(str);
                break;
            case 17513:
                p50Var = new p50(str);
                break;
            case 17514:
                p50Var = new p50(str);
                break;
        }
        taskCompletionSource.setException(p50Var);
    }

    @Override
    public final void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rvd rvdVar = (rvd) ((pwd) oa5Var).k();
        n93 n93Var = new n93(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = r6e.a;
        obtain.writeStrongBinder(n93Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rvdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
