package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class lef implements Handler.Callback {
    public final byte a;
    public final Object b;

    public lef(Object obj, byte b) {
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
        rgf rgfVar = (rgf) this.b;
        synchronized (rgfVar) {
            SparseArray sparseArray = rgfVar.e;
            jkf jkfVar = (jkf) sparseArray.get(i);
            if (jkfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            rgfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                jkfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (jkfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        jkfVar.b(null);
                        return true;
                    }
                    jkfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    jkfVar.b(bundle);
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
                    pif pifVar = (pif) this.b;
                    synchronized (pifVar.a) {
                        dcf dcfVar = (dcf) message.obj;
                        nef nefVar = (nef) pifVar.a.get(dcfVar);
                        if (nefVar != null && nefVar.b == 3) {
                            String valueOf = String.valueOf(dcfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = nefVar.f;
                            if (componentName == null) {
                                dcfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = dcfVar.b;
                                r0f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            nefVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    pif pifVar2 = (pif) this.b;
                    synchronized (pifVar2.a) {
                        dcf dcfVar2 = (dcf) message.obj;
                        nef nefVar2 = (nef) pifVar2.a.get(dcfVar2);
                        if (nefVar2 != null && nefVar2.a.isEmpty()) {
                            if (nefVar2.c) {
                                dcf dcfVar3 = nefVar2.e;
                                pif pifVar3 = nefVar2.h;
                                pifVar3.c.removeMessages(1, dcfVar3);
                                pifVar3.d.K(pifVar3.b, nefVar2);
                                nefVar2.c = false;
                                nefVar2.b = (byte) 2;
                            }
                            pifVar2.a.remove(dcfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
