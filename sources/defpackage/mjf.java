package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mjf extends xob implements vg0 {
    public TaskCompletionSource d;
    public final lrd[] e;

    public mjf(lrd[] lrdVarArr) {
        super(null, false, 9004);
        this.e = lrdVarArr;
    }

    @Override
    public final void a(aj9 aj9Var) {
        f40 f40Var;
        Status status = (Status) aj9Var;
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
                f40Var = new f40(str);
                break;
            case 17511:
                f40Var = new f40(str);
                break;
            case 17512:
            default:
                f40Var = new f40(str);
                break;
            case 17513:
                f40Var = new f40(str);
                break;
            case 17514:
                f40Var = new f40(str);
                break;
        }
        taskCompletionSource.setException(f40Var);
    }

    @Override
    public final void c(s25 s25Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        pfd pfdVar = (pfd) ((qgd) s25Var).k();
        v63 v63Var = new v63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = vqd.a;
        obtain.writeStrongBinder(v63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            pfdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
