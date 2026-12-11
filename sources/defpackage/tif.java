package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class tif implements Handler.Callback {
    public final byte a;
    public final Object b;

    public tif(Object obj, byte b) {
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
        zkf zkfVar = (zkf) this.b;
        synchronized (zkfVar) {
            SparseArray sparseArray = zkfVar.e;
            rof rofVar = (rof) sparseArray.get(i);
            if (rofVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            zkfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                rofVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (rofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        rofVar.b(null);
                        return true;
                    }
                    rofVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    rofVar.b(bundle);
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
                    xmf xmfVar = (xmf) this.b;
                    synchronized (xmfVar.a) {
                        lgf lgfVar = (lgf) message.obj;
                        vif vifVar = (vif) xmfVar.a.get(lgfVar);
                        if (vifVar != null && vifVar.b == 3) {
                            String valueOf = String.valueOf(lgfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = vifVar.f;
                            if (componentName == null) {
                                lgfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = lgfVar.b;
                                f5f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            vifVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    xmf xmfVar2 = (xmf) this.b;
                    synchronized (xmfVar2.a) {
                        lgf lgfVar2 = (lgf) message.obj;
                        vif vifVar2 = (vif) xmfVar2.a.get(lgfVar2);
                        if (vifVar2 != null && vifVar2.a.isEmpty()) {
                            if (vifVar2.c) {
                                lgf lgfVar3 = vifVar2.e;
                                xmf xmfVar3 = vifVar2.h;
                                xmfVar3.c.removeMessages(1, lgfVar3);
                                xmfVar3.d.J(xmfVar3.b, vifVar2);
                                vifVar2.c = false;
                                vifVar2.b = (byte) 2;
                            }
                            xmfVar2.a.remove(lgfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
