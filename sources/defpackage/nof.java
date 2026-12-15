package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nof extends rtb implements uh0 {
    public TaskCompletionSource d;
    public final mwd[] e;

    public nof(mwd[] mwdVarArr) {
        super(null, false, 9004);
        this.e = mwdVarArr;
    }

    @Override
    public final void a(an9 an9Var) {
        e50 e50Var;
        Status status = (Status) an9Var;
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
    public final void c(w55 w55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rkd rkdVar = (rkd) ((sld) w55Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = wvd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rkdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
