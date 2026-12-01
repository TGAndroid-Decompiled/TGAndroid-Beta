package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class qgd implements Continuation, db6, wr2, wre {
    public static final qgd b = new qgd((byte) 0);
    public final byte a;

    public qgd(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 2:
                vj7 vj7Var = (vj7) dn2Var.a(vj7.class);
                synchronized (gof.class) {
                    gof.a(new Object());
                }
                return new Object();
            default:
                return new koa((Context) dn2Var.a(Context.class));
        }
    }

    @Override
    public final void a(Object obj) {
        ((h35) obj).getClass();
    }

    @Override
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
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
