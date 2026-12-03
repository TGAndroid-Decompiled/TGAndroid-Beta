package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pkf extends upb implements jh0 {
    public TaskCompletionSource d;
    public final osd[] e;

    public pkf(osd[] osdVarArr) {
        super(null, false, 9004);
        this.e = osdVarArr;
    }

    @Override
    public final void a(tj9 tj9Var) {
        t40 t40Var;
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
    public final void c(o35 o35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rgd rgdVar = (rgd) ((shd) o35Var).k();
        p73 p73Var = new p73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yrd.a;
        obtain.writeStrongBinder(p73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rgdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
