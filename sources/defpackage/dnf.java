package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dnf extends jsb implements th0 {
    public TaskCompletionSource d;
    public final bvd[] e;

    public dnf(bvd[] bvdVarArr) {
        super(null, false, 9004);
        this.e = bvdVarArr;
    }

    @Override
    public final void a(em9 em9Var) {
        d50 d50Var;
        Status status = (Status) em9Var;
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
                d50Var = new d50(str);
                break;
            case 17511:
                d50Var = new d50(str);
                break;
            case 17512:
            default:
                d50Var = new d50(str);
                break;
            case 17513:
                d50Var = new d50(str);
                break;
            case 17514:
                d50Var = new d50(str);
                break;
        }
        taskCompletionSource.setException(d50Var);
    }

    @Override
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        fjd fjdVar = (fjd) ((gkd) h55Var).k();
        y73 y73Var = new y73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = lud.a;
        obtain.writeStrongBinder(y73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            fjdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
