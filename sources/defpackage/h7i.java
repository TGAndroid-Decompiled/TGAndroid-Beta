package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class h7i implements Handler.Callback {
    public final byte a;
    public final Object b;

    public h7i(Object obj, byte b) {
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
        m9i m9iVar = (m9i) this.b;
        synchronized (m9iVar) {
            SparseArray sparseArray = m9iVar.e;
            edi ediVar = (edi) sparseArray.get(i);
            if (ediVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            m9iVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                ediVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (ediVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        ediVar.b(null);
                        return true;
                    }
                    ediVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ediVar.b(bundle);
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
                    kbi kbiVar = (kbi) this.b;
                    synchronized (kbiVar.a) {
                        z4i z4iVar = (z4i) message.obj;
                        j7i j7iVar = (j7i) kbiVar.a.get(z4iVar);
                        if (j7iVar != null && j7iVar.b == 3) {
                            String valueOf = String.valueOf(z4iVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = j7iVar.f;
                            if (componentName == null) {
                                z4iVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = z4iVar.b;
                                dvh.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            j7iVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    kbi kbiVar2 = (kbi) this.b;
                    synchronized (kbiVar2.a) {
                        z4i z4iVar2 = (z4i) message.obj;
                        j7i j7iVar2 = (j7i) kbiVar2.a.get(z4iVar2);
                        if (j7iVar2 != null && j7iVar2.a.isEmpty()) {
                            if (j7iVar2.c) {
                                z4i z4iVar3 = j7iVar2.e;
                                kbi kbiVar3 = j7iVar2.h;
                                kbiVar3.c.removeMessages(1, z4iVar3);
                                kbiVar3.d.Q(kbiVar3.b, j7iVar2);
                                j7iVar2.c = false;
                                j7iVar2.b = (byte) 2;
                            }
                            kbiVar2.a.remove(z4iVar2);
                        }
                    }
                }
                return true;
        }
    }
}
