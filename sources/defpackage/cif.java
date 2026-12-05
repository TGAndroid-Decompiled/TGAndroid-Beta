package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class cif implements Handler.Callback {
    public final byte a;
    public final Object b;

    public cif(Object obj, byte b) {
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
        ikf ikfVar = (ikf) this.b;
        synchronized (ikfVar) {
            SparseArray sparseArray = ikfVar.e;
            aof aofVar = (aof) sparseArray.get(i);
            if (aofVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            ikfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                aofVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (aofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        aofVar.b(null);
                        return true;
                    }
                    aofVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    aofVar.b(bundle);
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
                    gmf gmfVar = (gmf) this.b;
                    synchronized (gmfVar.a) {
                        uff uffVar = (uff) message.obj;
                        eif eifVar = (eif) gmfVar.a.get(uffVar);
                        if (eifVar != null && eifVar.b == 3) {
                            String valueOf = String.valueOf(uffVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = eifVar.f;
                            if (componentName == null) {
                                uffVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = uffVar.b;
                                n4f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            eifVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    gmf gmfVar2 = (gmf) this.b;
                    synchronized (gmfVar2.a) {
                        uff uffVar2 = (uff) message.obj;
                        eif eifVar2 = (eif) gmfVar2.a.get(uffVar2);
                        if (eifVar2 != null && eifVar2.a.isEmpty()) {
                            if (eifVar2.c) {
                                uff uffVar3 = eifVar2.e;
                                gmf gmfVar3 = eifVar2.h;
                                gmfVar3.c.removeMessages(1, uffVar3);
                                gmfVar3.d.Q(gmfVar3.b, eifVar2);
                                eifVar2.c = false;
                                eifVar2.b = (byte) 2;
                            }
                            gmfVar2.a.remove(uffVar2);
                        }
                    }
                }
                return true;
        }
    }
}
