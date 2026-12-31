package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nmi extends xqe implements ei0 {
    public TaskCompletionSource d;
    public final uug[] e;

    public nmi(uug[] uugVarArr) {
        super(null, false, 9004);
        this.e = uugVarArr;
    }

    @Override
    public final void a(qi9 qi9Var) {
        t50 t50Var;
        Status status = (Status) qi9Var;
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
                t50Var = new t50(str);
                break;
            case 17511:
                t50Var = new t50(str);
                break;
            case 17512:
            default:
                t50Var = new t50(str);
                break;
            case 17513:
                t50Var = new t50(str);
                break;
            case 17514:
                t50Var = new t50(str);
                break;
        }
        taskCompletionSource.setException(t50Var);
    }

    @Override
    public final void c(w45 w45Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        cjg cjgVar = (cjg) ((akg) w45Var).k();
        x53 x53Var = new x53(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = eug.a;
        obtain.writeStrongBinder(x53Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            cjgVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
