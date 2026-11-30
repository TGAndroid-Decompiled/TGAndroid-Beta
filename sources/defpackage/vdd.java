package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class vdd implements Continuation, c96, cr2, cpe {
    public static final vdd b = new vdd((byte) 0);
    public final byte a;

    public vdd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void R(Object obj) {
        ((o15) obj).getClass();
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 2:
                rh7 rh7Var = (rh7) jm2Var.a(rh7.class);
                synchronized (mlf.class) {
                    mlf.a(new Object());
                }
                return new Object();
            default:
                return new xla((Context) jm2Var.a(Context.class));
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
