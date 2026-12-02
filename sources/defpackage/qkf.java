package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qkf extends upb implements ih0 {
    public TaskCompletionSource d;
    public final psd[] e;

    public qkf(psd[] psdVarArr) {
        super(null, false, 9004);
        this.e = psdVarArr;
    }

    @Override
    public final void a(tj9 tj9Var) {
        s40 s40Var;
        Status status = (Status) tj9Var;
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
                s40Var = new s40(str);
                break;
            case 17511:
                s40Var = new s40(str);
                break;
            case 17512:
            default:
                s40Var = new s40(str);
                break;
            case 17513:
                s40Var = new s40(str);
                break;
            case 17514:
                s40Var = new s40(str);
                break;
        }
        taskCompletionSource.setException(s40Var);
    }

    @Override
    public final void c(n35 n35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        sgd sgdVar = (sgd) ((thd) n35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = zrd.a;
        obtain.writeStrongBinder(o73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            sgdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
