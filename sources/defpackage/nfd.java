package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class nfd implements Continuation, fa6, dr2, uqe {
    public static final nfd b = new nfd((byte) 0);
    public final byte a;

    public nfd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void R(Object obj) {
        ((i25) obj).getClass();
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 2:
                ui7 ui7Var = (ui7) km2Var.a(ui7.class);
                synchronized (enf.class) {
                    enf.a(new Object());
                }
                return new Object();
            default:
                return new ena((Context) km2Var.a(Context.class));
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
