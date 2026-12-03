package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pkf extends tpb implements ih0 {
    public TaskCompletionSource d;
    public final osd[] e;

    public pkf(osd[] osdVarArr) {
        super(null, false, 9004);
        this.e = osdVarArr;
    }

    @Override
    public final void a(sj9 sj9Var) {
        s40 s40Var;
        Status status = (Status) sj9Var;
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
    public final void c(m35 m35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rgd rgdVar = (rgd) ((shd) m35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yrd.a;
        obtain.writeStrongBinder(o73Var);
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
