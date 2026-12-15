package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bpf extends eub implements uh0 {
    public TaskCompletionSource d;
    public final axd[] e;

    public bpf(axd[] axdVarArr) {
        super(null, false, 9004);
        this.e = axdVarArr;
    }

    @Override
    public final void a(gn9 gn9Var) {
        e50 e50Var;
        Status status = (Status) gn9Var;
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
                e50Var = new e50(str);
                break;
            case 17511:
                e50Var = new e50(str);
                break;
            case 17512:
            default:
                e50Var = new e50(str);
                break;
            case 17513:
                e50Var = new e50(str);
                break;
            case 17514:
                e50Var = new e50(str);
                break;
        }
        taskCompletionSource.setException(e50Var);
    }

    @Override
    public final void c(b65 b65Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        eld eldVar = (eld) ((fmd) b65Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = kwd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            eldVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
