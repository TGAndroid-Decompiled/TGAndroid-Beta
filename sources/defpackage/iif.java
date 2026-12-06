package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class iif implements Handler.Callback {
    public final byte a;
    public final Object b;

    public iif(Object obj, byte b) {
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
        okf okfVar = (okf) this.b;
        synchronized (okfVar) {
            SparseArray sparseArray = okfVar.e;
            gof gofVar = (gof) sparseArray.get(i);
            if (gofVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            okfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                gofVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (gofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        gofVar.b(null);
                        return true;
                    }
                    gofVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    gofVar.b(bundle);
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
                    mmf mmfVar = (mmf) this.b;
                    synchronized (mmfVar.a) {
                        agf agfVar = (agf) message.obj;
                        kif kifVar = (kif) mmfVar.a.get(agfVar);
                        if (kifVar != null && kifVar.b == 3) {
                            String valueOf = String.valueOf(agfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = kifVar.f;
                            if (componentName == null) {
                                agfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = agfVar.b;
                                r4f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            kifVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    mmf mmfVar2 = (mmf) this.b;
                    synchronized (mmfVar2.a) {
                        agf agfVar2 = (agf) message.obj;
                        kif kifVar2 = (kif) mmfVar2.a.get(agfVar2);
                        if (kifVar2 != null && kifVar2.a.isEmpty()) {
                            if (kifVar2.c) {
                                agf agfVar3 = kifVar2.e;
                                mmf mmfVar3 = kifVar2.h;
                                mmfVar3.c.removeMessages(1, agfVar3);
                                mmfVar3.d.b(mmfVar3.b, kifVar2);
                                kifVar2.c = false;
                                kifVar2.b = (byte) 2;
                            }
                            mmfVar2.a.remove(agfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
