package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class gvf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public gvf(Object obj, byte b) {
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
        lxf lxfVar = (lxf) this.b;
        synchronized (lxfVar) {
            SparseArray sparseArray = lxfVar.e;
            e1g e1gVar = (e1g) sparseArray.get(i);
            if (e1gVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            lxfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                e1gVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (e1gVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        e1gVar.b(null);
                        return true;
                    }
                    e1gVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    e1gVar.b(bundle);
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
                    kzf kzfVar = (kzf) this.b;
                    synchronized (kzfVar.a) {
                        xsf xsfVar = (xsf) message.obj;
                        ivf ivfVar = (ivf) kzfVar.a.get(xsfVar);
                        if (ivfVar != null && ivfVar.b == 3) {
                            String valueOf = String.valueOf(xsfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = ivfVar.f;
                            if (componentName == null) {
                                xsfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = xsfVar.b;
                                mif.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            ivfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    kzf kzfVar2 = (kzf) this.b;
                    synchronized (kzfVar2.a) {
                        xsf xsfVar2 = (xsf) message.obj;
                        ivf ivfVar2 = (ivf) kzfVar2.a.get(xsfVar2);
                        if (ivfVar2 != null && ivfVar2.a.isEmpty()) {
                            if (ivfVar2.c) {
                                xsf xsfVar3 = ivfVar2.e;
                                kzf kzfVar3 = ivfVar2.h;
                                kzfVar3.c.removeMessages(1, xsfVar3);
                                kzfVar3.d.C(kzfVar3.b, ivfVar2);
                                ivfVar2.c = false;
                                ivfVar2.b = (byte) 2;
                            }
                            kzfVar2.a.remove(xsfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
