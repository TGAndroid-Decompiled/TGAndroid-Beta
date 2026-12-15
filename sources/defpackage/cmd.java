package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class cmd implements Continuation, se6, et2, ixe {
    public static final cmd b = new cmd((byte) 0);
    public final byte a;

    public cmd(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 2:
                cn7 cn7Var = (cn7) mo2Var.a(cn7.class);
                synchronized (ttf.class) {
                    ttf.a(new Object());
                }
                return new Object();
            default:
                return new ysa((Context) mo2Var.a(Context.class));
        }
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void b(Object obj) {
        ((p65) obj).getClass();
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
