package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class phd implements Continuation, wb6, js2, vse {
    public static final phd b = new phd((byte) 0);
    public final byte a;

    public phd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void R(Object obj) {
        ((a45) obj).getClass();
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 2:
                ok7 ok7Var = (ok7) rn2Var.b(ok7.class);
                synchronized (gpf.class) {
                    gpf.a(new Object());
                }
                return new Object();
            default:
                return new zoa((Context) rn2Var.b(Context.class));
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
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
