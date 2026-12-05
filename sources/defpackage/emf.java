package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class emf extends hrb implements jh0 {
    public TaskCompletionSource d;
    public final eud[] e;

    public emf(eud[] eudVarArr) {
        super(null, false, 9004);
        this.e = eudVarArr;
    }

    @Override
    public final void a(zk9 zk9Var) {
        t40 t40Var;
        Status status = (Status) zk9Var;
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
                t40Var = new t40(str);
                break;
            case 17511:
                t40Var = new t40(str);
                break;
            case 17512:
            default:
                t40Var = new t40(str);
                break;
            case 17513:
                t40Var = new t40(str);
                break;
            case 17514:
                t40Var = new t40(str);
                break;
        }
        taskCompletionSource.setException(t40Var);
    }

    @Override
    public final void c(w35 w35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        gid gidVar = (gid) ((hjd) w35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = otd.a;
        obtain.writeStrongBinder(o73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            gidVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
