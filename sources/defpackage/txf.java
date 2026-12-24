package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class txf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public txf(Object obj, byte b) {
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
        yzf yzfVar = (yzf) this.b;
        synchronized (yzfVar) {
            SparseArray sparseArray = yzfVar.e;
            q3g q3gVar = (q3g) sparseArray.get(i);
            if (q3gVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            yzfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                q3gVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (q3gVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        q3gVar.b(null);
                        return true;
                    }
                    q3gVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    q3gVar.b(bundle);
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
                    w1g w1gVar = (w1g) this.b;
                    synchronized (w1gVar.a) {
                        kvf kvfVar = (kvf) message.obj;
                        vxf vxfVar = (vxf) w1gVar.a.get(kvfVar);
                        if (vxfVar != null && vxfVar.b == 3) {
                            String valueOf = String.valueOf(kvfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = vxfVar.f;
                            if (componentName == null) {
                                kvfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = kvfVar.b;
                                zkf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            vxfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    w1g w1gVar2 = (w1g) this.b;
                    synchronized (w1gVar2.a) {
                        kvf kvfVar2 = (kvf) message.obj;
                        vxf vxfVar2 = (vxf) w1gVar2.a.get(kvfVar2);
                        if (vxfVar2 != null && vxfVar2.a.isEmpty()) {
                            if (vxfVar2.c) {
                                kvf kvfVar3 = vxfVar2.e;
                                w1g w1gVar3 = vxfVar2.h;
                                w1gVar3.c.removeMessages(1, kvfVar3);
                                w1gVar3.d.F(w1gVar3.b, vxfVar2);
                                vxfVar2.c = false;
                                vxfVar2.b = (byte) 2;
                            }
                            w1gVar2.a.remove(kvfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
