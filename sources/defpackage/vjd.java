package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class vjd implements Continuation, rd6, ss2, bve {
    public static final vjd b = new vjd((byte) 0);
    public final byte a;

    public vjd(byte b2) {
        this.a = b2;
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void c(Object obj) {
        ((u55) obj).getClass();
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 2:
                zl7 zl7Var = (zl7) ao2Var.a(zl7.class);
                synchronized (mrf.class) {
                    mrf.a(new Object());
                }
                return new Object();
            default:
                return new jra((Context) ao2Var.a(Context.class));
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
