package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class u1g extends g4c implements gj0 {
    public TaskCompletionSource d;
    public final w9e[] e;

    public u1g(w9e[] w9eVarArr) {
        super(null, false, 9004);
        this.e = w9eVarArr;
    }

    @Override
    public final void a(vv9 vv9Var) {
        p60 p60Var;
        Status status = (Status) vv9Var;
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
                p60Var = new p60(str);
                break;
            case 17511:
                p60Var = new p60(str);
                break;
            case 17512:
            default:
                p60Var = new p60(str);
                break;
            case 17513:
                p60Var = new p60(str);
                break;
            case 17514:
                p60Var = new p60(str);
                break;
        }
        taskCompletionSource.setException(p60Var);
    }

    @Override
    public final void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        fyd fydVar = (fyd) ((dzd) yb5Var).k();
        ra3 ra3Var = new ra3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = g9e.a;
        obtain.writeStrongBinder(ra3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            fydVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
