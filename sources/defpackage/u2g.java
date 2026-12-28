package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
public final class u2g extends p75 {
    @Override
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = d3g.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        if (queryLocalInterface instanceof f3g) {
            return (f3g) queryLocalInterface;
        }
        return new b3g(iBinder);
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor != null && strArr != null) {
            super.e(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final sc4[] f() {
        return jgg.b;
    }

    @Override
    public final int i() {
        return 17895000;
    }

    @Override
    public final void j(jp5 jp5Var, Set set) {
        if (set != null) {
            super.j(jp5Var, set);
        }
    }

    @Override
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean x() {
        return true;
    }
}
