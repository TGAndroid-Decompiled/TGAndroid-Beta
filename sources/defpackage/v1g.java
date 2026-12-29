package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class v1g implements Continuation, ye6, qs2, jnh {
    public static final v1g b = new v1g((byte) 1);
    public final byte a;

    public v1g(byte b2) {
        this.a = b2;
    }

    public static void b(f2g f2gVar, boolean z) {
        String str;
        lt0 lt0Var;
        ew9 ew9Var;
        w1g g = z1g.g(f2gVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(f2gVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        y69.r(str, sb);
        if (z && g != null && (ew9Var = g.y) != null) {
            if (ew9Var.k0 && ew9Var.d0 != null) {
                ew9Var.t0();
                ew9Var.s0();
            }
        } else if (z && g != null && (lt0Var = g.p) != null && lt0Var.J) {
            lt0Var.i();
            lt0Var.g();
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void q(Object obj) {
        ((e85) obj).getClass();
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 3:
                do7 do7Var = (do7) vn2Var.b(do7.class);
                synchronized (tji.class) {
                    tji.a(new Object());
                }
                return new Object();
            default:
                return new ssa((Context) vn2Var.b(Context.class));
        }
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
}
