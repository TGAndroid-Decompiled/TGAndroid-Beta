package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ibi extends yee implements ki0 {
    public TaskCompletionSource d;
    public final ljg[] e;

    public ibi(ljg[] ljgVarArr) {
        super(null, false, 9004);
        this.e = ljgVarArr;
    }

    @Override
    public final void a(km9 km9Var) {
        y50 y50Var;
        Status status = (Status) km9Var;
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
    public final void c(p75 p75Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        s7g s7gVar = (s7g) ((r8g) p75Var).k();
        m73 m73Var = new m73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = vig.a;
        obtain.writeStrongBinder(m73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            s7gVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
