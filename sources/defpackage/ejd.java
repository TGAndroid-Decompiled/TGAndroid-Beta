package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class ejd implements Continuation, ic6, ks2, lue {
    public static final ejd b = new ejd((byte) 0);
    public final byte a;

    public ejd(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 2:
                al7 al7Var = (al7) rn2Var.a(al7.class);
                synchronized (vqf.class) {
                    vqf.a(new Object());
                }
                return new Object();
            default:
                return new hqa((Context) rn2Var.a(Context.class));
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void d(Object obj) {
        ((k45) obj).getClass();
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
