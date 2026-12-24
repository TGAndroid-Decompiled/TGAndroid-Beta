package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class kpd implements Continuation, ef6, ct2, q0f {
    public static final kpd b = new kpd((byte) 0);
    public final byte a;

    public kpd(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 2:
                eo7 eo7Var = (eo7) ko2Var.b(eo7.class);
                synchronized (bxf.class) {
                    bxf.a(new Object());
                }
                return new Object();
            default:
                return new pua((Context) ko2Var.b(Context.class));
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void e(Object obj) {
        ((x65) obj).getClass();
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
