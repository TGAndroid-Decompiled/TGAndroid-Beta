package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
public final class kjd implements Continuation, nc6, os2, que {
    public static final kjd b = new kjd((byte) 0);
    public final byte a;

    public kjd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void Q(Object obj) {
        ((q45) obj).getClass();
    }

    @Override
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 2:
                gl7 gl7Var = (gl7) vn2Var.b(gl7.class);
                synchronized (brf.class) {
                    brf.a(new Object());
                }
                return new Object();
            default:
                return new uqa((Context) vn2Var.b(Context.class));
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
