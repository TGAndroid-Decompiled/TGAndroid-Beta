package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bfi extends uhe implements ki0 {
    public TaskCompletionSource d;
    public final fng[] e;

    public bfi(fng[] fngVarArr) {
        super(null, false, 9004);
        this.e = fngVarArr;
    }

    @Override
    public final void a(do9 do9Var) {
        y50 y50Var;
        Status status = (Status) do9Var;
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
                y50Var = new y50(str);
                break;
            case 17511:
                y50Var = new y50(str);
                break;
            case 17512:
            default:
                y50Var = new y50(str);
                break;
            case 17513:
                y50Var = new y50(str);
                break;
            case 17514:
                y50Var = new y50(str);
                break;
        }
        taskCompletionSource.setException(y50Var);
    }

    @Override
    public final void c(q75 q75Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mbg mbgVar = (mbg) ((lcg) q75Var).k();
        n73 n73Var = new n73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = pmg.a;
        obtain.writeStrongBinder(n73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            mbgVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
