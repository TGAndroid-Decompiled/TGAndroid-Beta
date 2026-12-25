package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class cnd implements Continuation, dl6, kv2, t8f {
    public static final cnd b = new cnd((byte) 1);
    public final byte a;

    public cnd(byte b2) {
        this.a = b2;
    }

    public static void b(mnd mndVar, boolean z) {
        String str;
        nu0 nu0Var;
        y2a y2aVar;
        dnd g = gnd.g(mndVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(mndVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        hd9.r(str, sb);
        if (z && g != null && (y2aVar = g.y) != null) {
            if (y2aVar.k0 && y2aVar.d0 != null) {
                y2aVar.t0();
                y2aVar.s0();
            }
        } else if (z && g != null && (nu0Var = g.p) != null && nu0Var.J) {
            nu0Var.g();
            nu0Var.f();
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
        ((ic5) obj).getClass();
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
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 3:
                rt7 rt7Var = (rt7) pq2Var.a(rt7.class);
                synchronized (c5g.class) {
                    c5g.a(new Object());
                }
                return new Object();
            default:
                return new f1b((Context) pq2Var.a(Context.class));
        }
    }
}
