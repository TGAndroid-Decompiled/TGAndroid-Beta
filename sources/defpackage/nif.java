package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nif extends unb implements kg0 {
    public TaskCompletionSource d;
    public final lqd[] e;

    public nif(lqd[] lqdVarArr) {
        super(null, false, 9004);
        this.e = lqdVarArr;
    }

    @Override
    public final void a(zh9 zh9Var) {
        v30 v30Var;
        Status status = (Status) zh9Var;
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
                v30Var = new v30(str);
                break;
            case 17511:
                v30Var = new v30(str);
                break;
            case 17512:
            default:
                v30Var = new v30(str);
                break;
            case 17513:
                v30Var = new v30(str);
                break;
            case 17514:
                v30Var = new v30(str);
                break;
        }
        taskCompletionSource.setException(v30Var);
    }

    @Override
    public final void c(v15 v15Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        ped pedVar = (ped) ((qfd) v15Var).k();
        a63 a63Var = new a63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = vpd.a;
        obtain.writeStrongBinder(a63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            pedVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
