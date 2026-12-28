package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class byf implements Continuation, ue6, ps2, pjh {
    public static final byf b = new byf((byte) 1);
    public final byte a;

    public byf(byte b2) {
        this.a = b2;
    }

    public static void b(lyf lyfVar, boolean z) {
        String str;
        lt0 lt0Var;
        ku9 ku9Var;
        cyf g = fyf.g(lyfVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(lyfVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        g59.r(str, sb);
        if (z && g != null && (ku9Var = g.y) != null) {
            if (ku9Var.k0 && ku9Var.d0 != null) {
                ku9Var.t0();
                ku9Var.s0();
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
        ((d85) obj).getClass();
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 3:
                ym7 ym7Var = (ym7) un2Var.b(ym7.class);
                synchronized (zfi.class) {
                    zfi.a(new Object());
                }
                return new Object();
            default:
                return new zqa((Context) un2Var.b(Context.class));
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
