package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class q7f implements Continuation, zk6, ev2, itg {
    public static final q7f b = new q7f((byte) 1);
    public final byte a;

    public q7f(byte b2) {
        this.a = b2;
    }

    public static void b(b8f b8fVar, boolean z) {
        String str;
        ju0 ju0Var;
        s3a s3aVar;
        r7f g = v7f.g(b8fVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(b8fVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        de9.r(str, sb);
        if (z && g != null && (s3aVar = g.y) != null) {
            if (s3aVar.k0 && s3aVar.d0 != null) {
                s3aVar.t0();
                s3aVar.s0();
            }
        } else if (z && g != null && (ju0Var = g.p) != null && ju0Var.J) {
            ju0Var.g();
            ju0Var.f();
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void i(Object obj) {
        ((fc5) obj).getClass();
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
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 3:
                bu7 bu7Var = (bu7) jq2Var.a(bu7.class);
                synchronized (rph.class) {
                    rph.a(new Object());
                }
                return new Object();
            default:
                return new x1b((Context) jq2Var.a(Context.class));
        }
    }
}
