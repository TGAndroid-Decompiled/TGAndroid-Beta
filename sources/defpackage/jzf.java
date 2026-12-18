package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
public final class jzf implements Continuation {
    public final Object a;
    public final Object b;

    public jzf(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.a = new Messenger(iBinder);
            this.b = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.b = new ide(iBinder);
            this.a = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    @Override
    public final Object then(Task task) {
        i6a i6aVar = (i6a) this.a;
        Bundle bundle = (Bundle) this.b;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return i6aVar.d(bundle).onSuccessTask(cu3.d, r9d.a);
        }
        return task;
    }

    public jzf(Context context) {
        this.b = new AtomicLong(-1L);
        this.a = new ta5(context, di4.o, new q2c("mlkit:vision"), sa5.c);
    }

    public jzf(i6a i6aVar, Bundle bundle) {
        this.a = i6aVar;
        this.b = bundle;
    }
}
