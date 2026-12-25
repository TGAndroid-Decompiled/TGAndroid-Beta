package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class l0g extends a3c implements gj0 {
    public TaskCompletionSource d;
    public final n8e[] e;

    public l0g(n8e[] n8eVarArr) {
        super(null, false, 9004);
        this.e = n8eVarArr;
    }

    @Override
    public final void a(vu9 vu9Var) {
        p60 p60Var;
        Status status = (Status) vu9Var;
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
    public final void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        wwd wwdVar = (wwd) ((uxd) vb5Var).k();
        pa3 pa3Var = new pa3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = x7e.a;
        obtain.writeStrongBinder(pa3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            wwdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
