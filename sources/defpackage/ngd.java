package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class ngd implements Continuation, db6, wr2, tre {
    public static final ngd b = new ngd((byte) 0);
    public final byte a;

    public ngd(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 2:
                uj7 uj7Var = (uj7) dn2Var.a(uj7.class);
                synchronized (dof.class) {
                    dof.a(new Object());
                }
                return new Object();
            default:
                return new hoa((Context) dn2Var.a(Context.class));
        }
    }

    @Override
    public final void a(Object obj) {
        ((g35) obj).getClass();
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
