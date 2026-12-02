package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class ogf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public ogf(Object obj, byte b) {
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
        uif uifVar = (uif) this.b;
        synchronized (uifVar) {
            SparseArray sparseArray = uifVar.e;
            mmf mmfVar = (mmf) sparseArray.get(i);
            if (mmfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            uifVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                mmfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (mmfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        mmfVar.b(null);
                        return true;
                    }
                    mmfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    mmfVar.b(bundle);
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
                    skf skfVar = (skf) this.b;
                    synchronized (skfVar.a) {
                        gef gefVar = (gef) message.obj;
                        qgf qgfVar = (qgf) skfVar.a.get(gefVar);
                        if (qgfVar != null && qgfVar.b == 3) {
                            String valueOf = String.valueOf(gefVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = qgfVar.f;
                            if (componentName == null) {
                                gefVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = gefVar.b;
                                v2f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            qgfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    skf skfVar2 = (skf) this.b;
                    synchronized (skfVar2.a) {
                        gef gefVar2 = (gef) message.obj;
                        qgf qgfVar2 = (qgf) skfVar2.a.get(gefVar2);
                        if (qgfVar2 != null && qgfVar2.a.isEmpty()) {
                            if (qgfVar2.c) {
                                gef gefVar3 = qgfVar2.e;
                                skf skfVar3 = qgfVar2.h;
                                skfVar3.c.removeMessages(1, gefVar3);
                                skfVar3.d.L(skfVar3.b, qgfVar2);
                                qgfVar2.c = false;
                                qgfVar2.b = (byte) 2;
                            }
                            skfVar2.a.remove(gefVar2);
                        }
                    }
                }
                return true;
        }
    }
}
