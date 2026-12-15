package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class lkf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public lkf(Object obj, byte b) {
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
        rmf rmfVar = (rmf) this.b;
        synchronized (rmfVar) {
            SparseArray sparseArray = rmfVar.e;
            kqf kqfVar = (kqf) sparseArray.get(i);
            if (kqfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            rmfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                kqfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (kqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        kqfVar.b(null);
                        return true;
                    }
                    kqfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    kqfVar.b(bundle);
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
                    pof pofVar = (pof) this.b;
                    synchronized (pofVar.a) {
                        dif difVar = (dif) message.obj;
                        nkf nkfVar = (nkf) pofVar.a.get(difVar);
                        if (nkfVar != null && nkfVar.b == 3) {
                            String valueOf = String.valueOf(difVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = nkfVar.f;
                            if (componentName == null) {
                                difVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = difVar.b;
                                z6f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            nkfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    pof pofVar2 = (pof) this.b;
                    synchronized (pofVar2.a) {
                        dif difVar2 = (dif) message.obj;
                        nkf nkfVar2 = (nkf) pofVar2.a.get(difVar2);
                        if (nkfVar2 != null && nkfVar2.a.isEmpty()) {
                            if (nkfVar2.c) {
                                dif difVar3 = nkfVar2.e;
                                pof pofVar3 = nkfVar2.h;
                                pofVar3.c.removeMessages(1, difVar3);
                                pofVar3.d.X(pofVar3.b, nkfVar2);
                                nkfVar2.c = false;
                                nkfVar2.b = (byte) 2;
                            }
                            pofVar2.a.remove(difVar2);
                        }
                    }
                }
                return true;
        }
    }
}
