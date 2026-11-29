package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class hed implements Continuation, x96, zr2, ope {
    public static final hed b = new hed((byte) 0);
    public final byte a;

    public hed(byte b2) {
        this.a = b2;
    }

    @Override
    public final void R(Object obj) {
        ((j25) obj).getClass();
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 2:
                ni7 ni7Var = (ni7) hn2Var.a(ni7.class);
                synchronized (ylf.class) {
                    ylf.a(new Object());
                }
                return new Object();
            default:
                return new fma((Context) hn2Var.a(Context.class));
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
