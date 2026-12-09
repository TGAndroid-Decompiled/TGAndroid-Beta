package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class bjf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public bjf(Object obj, byte b) {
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
        hlf hlfVar = (hlf) this.b;
        synchronized (hlfVar) {
            SparseArray sparseArray = hlfVar.e;
            zof zofVar = (zof) sparseArray.get(i);
            if (zofVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            hlfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                zofVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (zofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        zofVar.b(null);
                        return true;
                    }
                    zofVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    zofVar.b(bundle);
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
                    fnf fnfVar = (fnf) this.b;
                    synchronized (fnfVar.a) {
                        tgf tgfVar = (tgf) message.obj;
                        djf djfVar = (djf) fnfVar.a.get(tgfVar);
                        if (djfVar != null && djfVar.b == 3) {
                            String valueOf = String.valueOf(tgfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = djfVar.f;
                            if (componentName == null) {
                                tgfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = tgfVar.b;
                                o5f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            djfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    fnf fnfVar2 = (fnf) this.b;
                    synchronized (fnfVar2.a) {
                        tgf tgfVar2 = (tgf) message.obj;
                        djf djfVar2 = (djf) fnfVar2.a.get(tgfVar2);
                        if (djfVar2 != null && djfVar2.a.isEmpty()) {
                            if (djfVar2.c) {
                                tgf tgfVar3 = djfVar2.e;
                                fnf fnfVar3 = djfVar2.h;
                                fnfVar3.c.removeMessages(1, tgfVar3);
                                fnfVar3.d.b(fnfVar3.b, djfVar2);
                                djfVar2.c = false;
                                djfVar2.b = (byte) 2;
                            }
                            fnfVar2.a.remove(tgfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
