package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pjf extends apb implements vg0 {
    public TaskCompletionSource d;
    public final ord[] e;

    public pjf(ord[] ordVarArr) {
        super(null, false, 9004);
        this.e = ordVarArr;
    }

    @Override
    public final void a(dj9 dj9Var) {
        f40 f40Var;
        Status status = (Status) dj9Var;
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
    public final void c(t25 t25Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        sfd sfdVar = (sfd) ((tgd) t25Var).k();
        v63 v63Var = new v63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yqd.a;
        obtain.writeStrongBinder(v63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            sfdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
