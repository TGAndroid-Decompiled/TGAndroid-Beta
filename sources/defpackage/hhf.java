package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hhf extends ymb implements lh0 {
    public TaskCompletionSource d;
    public final fpd[] e;

    public hhf(fpd[] fpdVarArr) {
        super(null, false, 9004);
        this.e = fpdVarArr;
    }

    @Override
    public final void a(ch9 ch9Var) {
        v40 v40Var;
        Status status = (Status) ch9Var;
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
                v40Var = new v40(str);
                break;
            case 17511:
                v40Var = new v40(str);
                break;
            case 17512:
            default:
                v40Var = new v40(str);
                break;
            case 17513:
                v40Var = new v40(str);
                break;
            case 17514:
                v40Var = new v40(str);
                break;
        }
        taskCompletionSource.setException(v40Var);
    }

    @Override
    public final void c(w15 w15Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        jdd jddVar = (jdd) ((ked) w15Var).k();
        w63 w63Var = new w63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = pod.a;
        obtain.writeStrongBinder(w63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            jddVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
