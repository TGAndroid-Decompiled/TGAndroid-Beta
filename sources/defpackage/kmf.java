package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kmf extends orb implements nh0 {
    public TaskCompletionSource d;
    public final jud[] e;

    public kmf(jud[] judVarArr) {
        super(null, false, 9004);
        this.e = judVarArr;
    }

    @Override
    public final void a(kl9 kl9Var) {
        y40 y40Var;
        Status status = (Status) kl9Var;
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
                y40Var = new y40(str);
                break;
            case 17511:
                y40Var = new y40(str);
                break;
            case 17512:
            default:
                y40Var = new y40(str);
                break;
            case 17513:
                y40Var = new y40(str);
                break;
            case 17514:
                y40Var = new y40(str);
                break;
        }
        taskCompletionSource.setException(y40Var);
    }

    @Override
    public final void c(c45 c45Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mid midVar = (mid) ((njd) c45Var).k();
        s73 s73Var = new s73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = ttd.a;
        obtain.writeStrongBinder(s73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            midVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
