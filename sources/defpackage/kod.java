package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class kod implements Continuation, fl6, mv2, caf {
    public static final kod b = new kod((byte) 1);
    public final byte a;

    public kod(byte b2) {
        this.a = b2;
    }

    public static void b(wod wodVar, boolean z) {
        String str;
        ou0 ou0Var;
        z3a z3aVar;
        lod g = ood.g(wodVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(wodVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        dg9.s(str, sb);
        if (z && g != null && (z3aVar = g.y) != null) {
            if (z3aVar.k0 && z3aVar.d0 != null) {
                z3aVar.t0();
                z3aVar.s0();
            }
        } else if (z && g != null && (ou0Var = g.p) != null && ou0Var.J) {
            ou0Var.g();
            ou0Var.f();
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void c(Object obj) {
        ((lc5) obj).getClass();
    }

    @Override
    public final Object then(Task task) {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 3:
                fu7 fu7Var = (fu7) rq2Var.a(fu7.class);
                synchronized (l6g.class) {
                    l6g.a(new Object());
                }
                return new Object();
            default:
                return new f2b((Context) rq2Var.a(Context.class));
        }
    }
}
