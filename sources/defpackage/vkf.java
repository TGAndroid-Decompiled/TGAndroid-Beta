package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class vkf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public vkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        bnf bnfVar = (bnf) this.b;
        synchronized (bnfVar) {
            SparseArray sparseArray = bnfVar.e;
            uqf uqfVar = (uqf) sparseArray.get(i);
            if (uqfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            bnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                uqfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (uqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        uqfVar.b(null);
                        return true;
                    }
                    uqfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    uqfVar.b(bundle);
                    return true;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return false;
                    }
                    zof zofVar = (zof) this.b;
                    synchronized (zofVar.a) {
                        nif nifVar = (nif) message.obj;
                        xkf xkfVar = (xkf) zofVar.a.get(nifVar);
                        if (xkfVar != null && xkfVar.b == 3) {
                            String valueOf = String.valueOf(nifVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = xkfVar.f;
                            if (componentName == null) {
                                nifVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = nifVar.b;
                                j7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            xkfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    zof zofVar2 = (zof) this.b;
                    synchronized (zofVar2.a) {
                        nif nifVar2 = (nif) message.obj;
                        xkf xkfVar2 = (xkf) zofVar2.a.get(nifVar2);
                        if (xkfVar2 != null && xkfVar2.a.isEmpty()) {
                            if (xkfVar2.c) {
                                nif nifVar3 = xkfVar2.e;
                                zof zofVar3 = xkfVar2.h;
                                zofVar3.c.removeMessages(1, nifVar3);
                                zofVar3.d.X(zofVar3.b, xkfVar2);
                                xkfVar2.c = false;
                                xkfVar2.b = (byte) 2;
                            }
                            zofVar2.a.remove(nifVar2);
                        }
                    }
                }
                return true;
        }
    }
}
